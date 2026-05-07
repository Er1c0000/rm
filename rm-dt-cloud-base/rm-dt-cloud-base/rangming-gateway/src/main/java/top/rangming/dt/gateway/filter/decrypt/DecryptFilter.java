package top.rangming.dt.gateway.filter.decrypt;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.digest.MD5;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.reactivestreams.Publisher;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferFactory;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.core.io.buffer.DefaultDataBufferFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpRequestDecorator;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.http.server.reactive.ServerHttpResponseDecorator;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.MultiValueMap;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * 数据加解密全局过滤器
 * 只对 /webApi/** 路径生效
 */
@Slf4j
@Component
public class DecryptFilter implements GlobalFilter, Ordered {

    // SM4加密密钥
    private static final String SM4_KEY = "e9f7pe58t94puyks";

    // 签名密钥
    private static final String SECRET = "obl14qkucsl4ypzgtw6elh9ajjz1ble8";

    // 时间戳过期时间（30分钟）
    private static final long TIMESTAMP_EXPIRE = 30 * 60 * 1000;

    // 需要加解密的路径模式
    private static final String DECRYPT_PATH_PATTERN = "/webApi/**";

    private final SymmetricCrypto sm4;
    private final AntPathMatcher pathMatcher;

    public DecryptFilter() {
        // 初始化SM4加密器
        this.sm4 = new SM4(Mode.ECB, Padding.PKCS5Padding, SM4_KEY.getBytes(StandardCharsets.UTF_8));
        this.pathMatcher = new AntPathMatcher();
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();

        // 只处理 /webApi/** 路径
        if (!pathMatcher.match(DECRYPT_PATH_PATTERN, path)) {
            return chain.filter(exchange);
        }

        log.info("[加解密网关]请求路径:{}", path);

        // 获取URL参数
        MultiValueMap<String, String> queryParams = exchange.getRequest().getQueryParams();
        String ts = queryParams.getFirst("ts");
        String sign = queryParams.getFirst("sign");
        String appId = queryParams.getFirst("appId");
        String type = queryParams.getFirst("type");

        log.info("[加解密网关]请求参数: ts={}, sign={}, appId={}, type={}", ts, sign, appId, type);

        // 验证时间戳（type为空或为1时才验证）
        if (StrUtil.isEmpty(type) || "1".equals(type)) {
            if (StrUtil.isEmpty(ts)) {
                return setErrorResponse(exchange, "缺少时间戳参数");
            }

            long localTs = System.currentTimeMillis();
            try {
                long requestTs = Long.parseLong(ts);
                if ((localTs - requestTs) > TIMESTAMP_EXPIRE) {
                    log.error("请求报文已过期：时间戳参数已过期30分钟");
                    return setErrorResponse(exchange, "请求报文已过期");
                }
            } catch (NumberFormatException e) {
                return setErrorResponse(exchange, "时间戳格式错误");
            }
        }

        // 检查Content-Type
        MediaType mediaType = exchange.getRequest().getHeaders().getContentType();
        if (mediaType == null || (!MediaType.APPLICATION_JSON.isCompatibleWith(mediaType)
                && !MediaType.APPLICATION_JSON_UTF8.isCompatibleWith(mediaType))) {
            log.warn("[加解密网关]非JSON请求，直接放行");
            return chain.filter(exchange);
        }

        // 读取原始请求体 - 修改这里
        return DataBufferUtils.join(exchange.getRequest().getBody())
                .defaultIfEmpty(new DefaultDataBufferFactory().wrap(new byte[0]))  // 添加默认值
                .flatMap(dataBuffer -> {
                    byte[] bytes = new byte[dataBuffer.readableByteCount()];
                    dataBuffer.read(bytes);
                    DataBufferUtils.release(dataBuffer);

                    String bodyStr = new String(bytes, StandardCharsets.UTF_8);
                    log.info("[加解密网关]请求加密数据:{}", bodyStr);

                    if (StrUtil.isEmpty(bodyStr)) {
                        return setErrorResponse(exchange, "请求体为空");
                    }

                    try {
                        // 解析请求体，获取加密的data字段
                        JSONObject requestJson = JSONUtil.parseObj(bodyStr);
                        String encryptedData = requestJson.getStr("data");

                        if (StrUtil.isEmpty(encryptedData)) {
                            return setErrorResponse(exchange, "请求数据data字段为空");
                        }

                        // SM4解密
                        String decryptedData = sm4.decryptStr(encryptedData);
                        log.info("[加解密网关]请求数据解密:{}", decryptedData);

                        // 验证签名（type为空或为1时才验证）
                        if (StrUtil.isEmpty(type) || "1".equals(type)) {
                            Map<String, Object> dataMap = JSONUtil.parseObj(decryptedData).toBean(HashMap.class);
                            boolean signValid = checkSign(dataMap, sign, ts, appId);
                            if (!signValid) {
                                return setErrorResponse(exchange, "验签失败");
                            }
                        }

                        // 将解密后的数据作为新的请求体
                        byte[] newBodyBytes = decryptedData.getBytes(StandardCharsets.UTF_8);

                        // 构建新的请求
                        ServerHttpRequest newRequest = new ServerHttpRequestDecorator(exchange.getRequest()) {
                            @Override
                            public HttpHeaders getHeaders() {
                                HttpHeaders httpHeaders = new HttpHeaders();
                                httpHeaders.putAll(super.getHeaders());
                                httpHeaders.setContentLength(newBodyBytes.length);
                                return httpHeaders;
                            }

                            @Override
                            public Flux<DataBuffer> getBody() {
                                DataBufferFactory dataBufferFactory = new DefaultDataBufferFactory();
                                return Flux.just(dataBufferFactory.wrap(newBodyBytes));
                            }
                        };

                        // 构建响应装饰器，用于加密响应
                        ServerHttpResponse newResponse = new ServerHttpResponseDecorator(exchange.getResponse()) {
                            @Override
                            public Mono<Void> writeWith(Publisher<? extends DataBuffer> body) {
                                if (body instanceof Flux) {
                                    Flux<? extends DataBuffer> fluxBody = (Flux<? extends DataBuffer>) body;

                                    return super.writeWith(fluxBody.buffer().map(dataBuffers -> {
                                        // 合并所有DataBuffer
                                        DataBufferFactory bufferFactory = getDelegate().bufferFactory();
                                        DataBuffer joinedBuffer = bufferFactory.join(dataBuffers);

                                        byte[] content = new byte[joinedBuffer.readableByteCount()];
                                        joinedBuffer.read(content);
                                        DataBufferUtils.release(joinedBuffer);

                                        String originalResponse = new String(content, StandardCharsets.UTF_8);
                                        log.info("[加解密网关]返回原始报文：{}", originalResponse);

                                        // SM4加密响应
                                        String encryptedResponse = sm4.encryptHex(originalResponse);

                                        // 构建统一响应格式
                                        Map<String, Object> response = new HashMap<>();
                                        response.put("success", true);
                                        response.put("message", "success");
                                        response.put("errorcode", "0");
                                        response.put("timestamp", System.currentTimeMillis());
                                        response.put("result", encryptedResponse);

                                        String responseStr = JSONUtil.toJsonStr(response);
                                        log.info("[加解密网关]返回加密后报文：{}", responseStr);

                                        byte[] responseBytes = responseStr.getBytes(StandardCharsets.UTF_8);

                                        // 设置响应头
                                        HttpHeaders respHeaders = getDelegate().getHeaders();
                                        respHeaders.setContentLength(responseBytes.length);
                                        respHeaders.setContentType(MediaType.APPLICATION_JSON);

                                        return bufferFactory.wrap(responseBytes);
                                    }));
                                }
                                return super.writeWith(body);
                            }
                        };

                        // 继续过滤链
                        return chain.filter(exchange.mutate()
                                .request(newRequest)
                                .response(newResponse)
                                .build());

                    } catch (Exception e) {
                        log.error("[加解密网关]处理请求异常", e);
                        return setErrorResponse(exchange, "解密失败：" + e.getMessage());
                    }
                });
    }


    /**
     * 验证签名
     */
    private boolean checkSign(Map<String, Object> params, String sign, String timestamp, String appId) {
        if (StrUtil.isEmpty(sign) || StrUtil.isEmpty(timestamp) || StrUtil.isEmpty(appId)) {
            log.error("签名参数不完整");
            return false;
        }

        String localSign = getSign(params, timestamp, appId);
        boolean valid = sign.equals(localSign);

        if (!valid) {
            log.error("请求报文签名结果：{}，服务端签名结果：{}", sign, localSign);
        }

        return valid;
    }

    /**
     * 生成签名
     * 算法：将参数按key正序排序，拼接成 a=1&b=2&c=3 格式，再拼接timestamp和secret，进行MD5加密并转大写
     * 注意：空字符串字段不参与签名
     */
    private String getSign(Map<String, Object> params, String timestamp, String appId) {
        // 使用TreeMap自动按key排序，并且过滤空值
        Map<String, Object> treeMap = new TreeMap<>();
        params.forEach((k, v) -> {
            if (v != null && !v.toString().isEmpty()) {
                treeMap.put(k, v);
            }
        });

        // 拼接参数
        String paramStr = treeMap.entrySet().stream()
                .map(entry -> entry.getKey() + "=" + entry.getValue())
                .collect(Collectors.joining("&"));

        // 拼接时间戳和密钥
        String signStr = paramStr + timestamp + SECRET;
        log.info("[加解密网关]签名原文：{}", signStr);

        // MD5加密并转大写
        String sign = MD5.create().digestHex(signStr).toUpperCase();
        return sign;
    }

    /**
     * 设置错误响应
     */
    private Mono<Void> setErrorResponse(ServerWebExchange exchange, String message) {
        ServerHttpResponse response = exchange.getResponse();
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        response.setStatusCode(HttpStatus.OK);

        log.error("处理失败返回：{}", message);

        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        result.put("message", message);
        result.put("errorcode", "-1");
        result.put("timestamp", System.currentTimeMillis());
        result.put("result", null);

        String resultStr = JSONUtil.toJsonStr(result);
        byte[] bytes = resultStr.getBytes(StandardCharsets.UTF_8);

        DataBuffer buffer = response.bufferFactory().wrap(bytes);
        return response.writeWith(Mono.just(buffer));
    }

    @Override
    public int getOrder() {
        // 设置为最高优先级，确保在其他过滤器之前执行
        return Ordered.HIGHEST_PRECEDENCE;
    }
}