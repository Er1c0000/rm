package com.dtsp.monitor.gateway.core.filter;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.dtsp.monitor.base.common.constant.AuthConstant;
import com.dtsp.monitor.base.common.constant.Sm4Constant;
import com.dtsp.monitor.base.common.utils.ResultUtil;
import com.dtsp.monitor.base.common.utils.StrUtils;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.base.redis.service.RedisService;
import com.dtsp.monitor.gateway.core.config.properties.IgnoreWhiteProperties;
import com.dtsp.monitor.gateway.core.config.properties.TokenProperties;
import com.dtsp.monitor.gateway.core.constants.CommonConstant;
import com.dtsp.monitor.gateway.core.request.GatewayDataRequest;
import com.dtsp.monitor.gateway.core.util.SignUtil;
import lombok.extern.slf4j.Slf4j;
import org.reactivestreams.Publisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.factory.rewrite.CachedBodyOutputMessage;
import org.springframework.cloud.gateway.support.BodyInserterContext;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpRequestDecorator;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.http.server.reactive.ServerHttpResponseDecorator;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserter;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import javax.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;

/**
* @ProjectName:  dtsp-gateway-core
* @Description: 授权过滤
* @Author: mlx99
* @Date: 2022/3/4 11:56
* @version v1.0
*/
@Slf4j
@Component
public class AuthFilter implements GlobalFilter, Ordered
{
    // 排除过滤的 uri 地址，nacos自行添加
    @Autowired
    private IgnoreWhiteProperties ignoreWhite;

    @Autowired
    private TokenProperties tokenProperties;

    @Resource
    private RedisService redisService;

    @Autowired
    private SignUtil signUtil;

    public static void main(String[] args) {
        String s = "D65DB00A2783EEF35C52ABB499C6D1381392131473DE1B58C72B96692E4F851491CCBDFA576561F30F09FF4574DD817AFEA2F0EC757655A239F0A21D3C972332C71BB27646B7A46BFB5B4DED3658A25ADBDC469147DFBEAAE43B3785FB375560";
        String secret = "e9f7pe58t94puyks";
        System.out.println(secret);
        SymmetricCrypto sm4 = new SM4(Mode.ECB, Padding.PKCS5Padding, Sm4Constant.secret.getBytes(StandardCharsets.UTF_8));
        System.out.println(sm4.decryptStr(s));
        System.out.println(sm4.encryptHex("{\"name\":\"张三\",\"idCard\":\"412125198812141547\"}"));

        JSONObject json = new JSONObject();
        json.set("reviewtype", "4");

        JSONObject json1 = new JSONObject();
        json1.set("carnum", "1492216681645589");
        json1.set("result","0");
        json1.set("step","transfer");

        json.set("data", json1);
        String req = sm4.encryptHex(json.toString());
        Result response = ResultUtil.data(req);
        System.out.println(JSONUtil.toJsonStr(response));
    }

    /**
     * 请求过滤处理
     * @param exchange
     * @param chain
     * @return
     */
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String url = exchange.getRequest().getURI().getPath();
        // 跳过不需要验证的路径
        if (CollectionUtil.isNotEmpty(ignoreWhite.getWhiteList()) && StrUtils.matches(url, ignoreWhite.getWhiteList()))
        {
            return chain.filter(exchange);
        }
        log.info("[网关处理]请求路径:{}", url);

        MultiValueMap<String, String> param = exchange.getRequest().getQueryParams();
        log.info("[网关处理]请求参数:{}", param.toString());
        String ts = param.getFirst("ts");
        String type = param.getFirst("type");
        long localTs = System.currentTimeMillis();
        if(StrUtil.isEmpty(type) || type.equals("1")) {
            if ((localTs - Long.valueOf(ts)) > 30 * 60 * 1000) {
                log.error("请求报文已过期：时间戳参数已过期30分钟");
                return setUnauthorizedResponse(exchange, "请求报文已过期");
            }
        }
        String sign = param.getFirst("sign");
        String appId = param.getFirst("appId");

        log.info("[网关处理]请求参数: ts:{}, sign:{}, appId:{}", ts, sign, appId);

        MediaType mediaType = exchange.getRequest().getHeaders().getContentType();
        if (MediaType.APPLICATION_JSON.isCompatibleWith(mediaType) || MediaType.APPLICATION_JSON_UTF8.isCompatibleWith(mediaType)) {
            DataBuffer body = exchange.getAttributeOrDefault("cachedRequestBody", null);
            String bodyStr = body.toString(StandardCharsets.UTF_8);
            log.info("[网关处理]请求数据:{}", bodyStr);
            GatewayDataRequest request = JSONUtil.toBean(bodyStr, GatewayDataRequest.class);
            String data = request.getData();
            SymmetricCrypto sm4 = new SM4(Mode.ECB, Padding.PKCS5Padding, Sm4Constant.secret.getBytes(StandardCharsets.UTF_8));
            String req = sm4.decryptStr(data);
            log.info("[网关处理]请求数据解密:{}", req);
            Map map = JSONUtil.parseObj(req).toBean(HashMap.class);
            if(StrUtil.isEmpty(type) || type.equals("1")) {
                boolean bo = this.signUtil.checkSign(map, sign, ts, appId);
                if (!bo) {
                    return setUnauthorizedResponse(exchange, "验签失败");
                }
            }
            // 将修改后的字符串转换回DataBuffer
            byte[] modifiedBytes = req.getBytes(StandardCharsets.UTF_8);
            DataBuffer modifiedDataBuffer = exchange.getResponse().bufferFactory().wrap(modifiedBytes);

            // 替换请求体
            return chain.filter(exchange.mutate().request(new ServerHttpRequestDecorator(exchange.getRequest()) {
                @Override
                public Flux<DataBuffer> getBody() {
                    return Flux.just(modifiedDataBuffer);
                }

                /**
                 * 重置报文长度，防止400错误
                 * @return
                 */
                @Override
                public HttpHeaders getHeaders() {
                    long contentLength = modifiedBytes.length;
                    HttpHeaders httpHeaders = new HttpHeaders();
                    httpHeaders.putAll(super.getHeaders());
                    if (contentLength > 0L) {
                        httpHeaders.setContentLength(contentLength);
                    } else {
                        httpHeaders.set("Transfer-Encoding", "chunked");
                    }
                    return httpHeaders;
                }
            }).response(new ServerHttpResponseDecorator(exchange.getResponse()) {

                @Override
                public Mono<Void> writeWith(Publisher<? extends DataBuffer> publisher) {

                    HttpHeaders httpHeaders = new HttpHeaders();
                    httpHeaders.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString());

                    ClientResponse clientResponse = ClientResponse
                            .create(exchange.getResponse().getStatusCode())
                            .headers(headers -> headers.putAll(httpHeaders))
                            .body(Flux.from(publisher)).build();

                    //修改body
                    Mono<String> modifiedBody = clientResponse.bodyToMono(String.class)
                            .flatMap(originalBody -> modifyBody()
                                    .apply(exchange,Mono.just(originalBody)));

                    BodyInserter bodyInserter = BodyInserters.fromPublisher(modifiedBody,
                            String.class);
                    CachedBodyOutputMessage outputMessage = new CachedBodyOutputMessage(
                            exchange, exchange.getResponse().getHeaders());
                    return bodyInserter.insert(outputMessage, new BodyInserterContext())
                            .then(Mono.defer(() -> {
                                Flux<DataBuffer> messageBody = outputMessage.getBody();
                                HttpHeaders headers = getDelegate().getHeaders();
                                if (!headers.containsKey(HttpHeaders.TRANSFER_ENCODING)) {
                                    messageBody = messageBody.doOnNext(data -> headers
                                            .setContentLength(data.readableByteCount()));
                                }
                                return getDelegate().writeWith(messageBody);
                            }));
                }

                /**
                 * 修改body
                 * @return apply 返回Mono<String>，数据是修改后的body
                 */
                private BiFunction<ServerWebExchange,Mono<String>,Mono<String>> modifyBody(){
                    return (exchange,json)-> {
                        AtomicReference<String> result = new AtomicReference<>();
                        log.info("[网关处理]返回原始报文：{}", json.block());
                        String encryptHex = sm4.encryptHex( json.block());
                        Result response = ResultUtil.data(encryptHex);
                        log.info("[网关处理]返回加密后报文：{}", JSONUtil.toJsonStr(response));
                        result.set(JSONUtil.toJsonStr(response));
                        return Mono.just(result.get());
                    };
                }

                @Override
                public Mono<Void> writeAndFlushWith(
                        Publisher<? extends Publisher<? extends DataBuffer>> body) {
                    return writeWith(Flux.from(body).flatMapSequential(p -> p));
                }

            }).build());
        }

        ServerHttpRequest mutableReq = exchange.getRequest().mutate().build();
        ServerWebExchange mutableExchange = exchange.mutate().request(mutableReq).build();
        return chain.filter(mutableExchange);
    }



    @Override
    public int getOrder() {
        return -2;
    }

    private Mono<Void> setUnauthorizedResponse(ServerWebExchange exchange, String msg)
    {
        ServerHttpResponse response = exchange.getResponse();
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        response.setStatusCode(HttpStatus.OK);
        log.error("处理失败返回：{}", msg);
        return response.writeWith(Mono.fromSupplier(() -> {
            DataBufferFactory bufferFactory = response.bufferFactory();
            return bufferFactory.wrap(JSON.toJSONBytes(ResultUtil.error(CommonConstant.UNAUTH.toString(), msg)));
        }));
    }

    private String getTokenKey(Integer userId, String prix)
    {
        return AuthConstant.LOGIN_TOKEN_KEY + prix + userId;
    }

    private String getTokenValue(Integer userId, String prix)
    {
        Object o = redisService.getCacheObject(getTokenKey(userId, prix));
        if(ObjectUtil.isNull(o)) {
            return null;
        }
        return o.toString();
    }

    /**
     * 获取请求token
     */
    private String getToken(ServerHttpRequest request)
    {
        String token = request.getHeaders().getFirst(AuthConstant.HEADER);
        if (StrUtil.isNotEmpty(token) && token.startsWith(AuthConstant.TOKEN_PREFIX))
        {
            token = token.replace(AuthConstant.TOKEN_PREFIX, "");
        }
        return token;
    }

    /**
     * 解析token
     * @param accessToken
     * @return
     */
    /*private LoginUserVo checkJWT(String accessToken) {
        //JWT解密
        Claims claims = null;
        try {
            claims = JwtUtil.checkJWT(accessToken);
        } catch (Exception e) {
        }
        if(ObjectUtil.isNull(claims)) {
            return null;
        }
        Integer userId = Long.valueOf(claims.get("id").toString()).intValue();
        String name = (String) claims.get("name");
        Integer userType = Integer.valueOf(claims.get("userType").toString());
        if(ObjectUtil.isEmpty(claims.get("orgId"))) {
            return null;
        }
        Integer orgId = Integer.valueOf(claims.get("orgId").toString());
        LoginUserVo loginUserVo = LoginUserVo.builder().id(userId).name(name).userType(userType).orgId(orgId).build();
        if(ObjectUtil.isNull(userId)) {
            return null;
        }
        String prix = accessToken.substring(accessToken.length() - AuthConstant.TOKEN_LEN, accessToken.length());
        if(tokenProperties.isSingle()) {
            String token = "";
            if(redisService.hasKey(getTokenKey(userId, ""))) {
                token = getTokenValue(userId, "");
            } else if(redisService.hasKey(getTokenKey(userId, prix))) {
                token = getTokenValue(userId, prix);
                redisService.deleteObject(getTokenKey(userId, prix));
                redisService.setCacheObject(getTokenKey(userId, ""), token, tokenProperties.getTokenExpire(), TimeUnit.MINUTES);
            }
            if(StrUtil.isBlank(token) || !accessToken.equals(token)) {
                return null;
            }
        } else {
            String token = getTokenValue(userId, prix);
            if(StrUtil.isBlank(token) || !accessToken.equals(token)) {
                return null;
            }
        }
        return loginUserVo;
    }*/
}