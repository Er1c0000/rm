package top.rangming.dt;

import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.digest.MD5;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * 加解密网关测试工具
 * 用于生成测试请求和解析响应
 */
public class GatewayTestUtil {

    // SM4加密密钥
    private static final String SM4_KEY = "e9f7pe58t94puyks";

    // 签名密钥
    private static final String SECRET = "obl14qkucsl4ypzgtw6elh9ajjz1ble8";

    // 应用ID
    private static final String APP_ID = "t1000001";

    private static final SymmetricCrypto sm4 = new SM4(Mode.ECB, Padding.PKCS5Padding, SM4_KEY.getBytes(StandardCharsets.UTF_8));

    /**
     * 生成完整的请求URL和请求体
     */
    public static void generateRequest() {
        // 1. 准备业务数据（根据txt文件中的实际数据）
        JSONObject businessData = new JSONObject();
        businessData.put("inscode", "123456789");
        businessData.put("stunum", "1610377469645502");
        businessData.put("cardtype", "2");
        businessData.put("idcard", "$person.idCard");
        businessData.put("nationality", "中国");
        businessData.put("name", "$person.fullName");
        businessData.put("sex", "1");
        businessData.put("phone", "$phone.mobile");
        businessData.put("address", "$location.city$location.streetAddress");
        businessData.put("photo", 0);
        businessData.put("photo1", 0);
        businessData.put("fingerprint", 1);
        businessData.put("busitype", "1");
        businessData.put("drilicnum", "1");
        businessData.put("fstdrilicdate", "1");
        businessData.put("perdritype", "1");
        businessData.put("traintype", "1");
        businessData.put("applydate", "1");
        businessData.put("contractno", "1");
        businessData.put("Ocardtype", "1");
        businessData.put("Ocardpid", "1");
        businessData.put("Ocardstu", "1");
        businessData.put("isotherprovince", "1");
        businessData.put("Openingdate", "20251010");

        System.out.println("========== 步骤1：原始业务数据 ==========");
        System.out.println(JSONUtil.toJsonPrettyStr(businessData));

        // 2. 生成时间戳
        long timestamp = System.currentTimeMillis();
        System.out.println("\n========== 步骤2：时间戳 ==========");
        System.out.println(timestamp);

        // 3. 生成签名
        Map<String, Object> dataMap = businessData.toBean(TreeMap.class);
        String sign = generateSign(dataMap, String.valueOf(timestamp));
        System.out.println("\n========== 步骤3：签名 ==========");
        System.out.println("签名原文: " + getSignStr(dataMap, String.valueOf(timestamp)));
        System.out.println("签名结果: " + sign);

        // 4. SM4加密业务数据
        String encryptedData = sm4.encryptHex(businessData.toString());
        System.out.println("\n========== 步骤4：SM4加密后的数据 ==========");
        System.out.println(encryptedData);

        // 5. 构建请求体
        JSONObject requestBody = new JSONObject();
        requestBody.set("data", encryptedData);
        System.out.println("\n========== 步骤5：请求体（复制到Postman的Body） ==========");
        System.out.println(JSONUtil.toJsonPrettyStr(requestBody));

        // 6. 构建完整URL
        String url = String.format("http://localhost:8080/webApi/student?ts=%s&sign=%s&appId=%s",
                timestamp, sign, APP_ID);
        System.out.println("\n========== 步骤6：完整请求URL（复制到Postman的URL栏） ==========");
        System.out.println(url);

        // 7. 生成Postman详细配置
        System.out.println("\n========== 步骤7：Postman完整配置 ==========");
        System.out.println("┌─────────────────────────────────────────────");
        System.out.println("│ Method: POST");
        System.out.println("│");
        System.out.println("│ URL:");
        System.out.println("│ " + url);
        System.out.println("│");
        System.out.println("│ Headers:");
        System.out.println("│   Content-Type: application/json");
        System.out.println("│");
        System.out.println("│ Body (选择raw - JSON):");
        System.out.println("│ " + requestBody.toString());
        System.out.println("└─────────────────────────────────────────────");

        // 8. 生成curl命令
        System.out.println("\n========== 步骤8：Curl测试命令（可直接复制执行） ==========");
        System.out.println(generateCurlCommand(url, requestBody.toString()));
    }

    /**
     * 解析响应数据
     */
    public static void parseResponse(String responseJson) {
        System.out.println("\n========== 解析响应 ==========");
        System.out.println("原始响应：" + responseJson);

        try {
            JSONObject response = JSONUtil.parseObj(responseJson);
            String encryptedResult = response.getStr("result");

            if (encryptedResult != null && !encryptedResult.isEmpty()) {
                // SM4解密
                String decryptedResult = sm4.decryptStr(encryptedResult);
                System.out.println("\n解密后的业务数据：");
                System.out.println(JSONUtil.toJsonPrettyStr(JSONUtil.parseObj(decryptedResult)));
            } else {
                System.out.println("响应中没有加密数据");
            }
        } catch (Exception e) {
            System.err.println("解析失败：" + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 生成签名
     */
    private static String generateSign(Map<String, Object> params, String timestamp) {
        String signStr = getSignStr(params, timestamp);
        return MD5.create().digestHex(signStr).toUpperCase();
    }

    /**
     * 获取签名原文
     */
    private static String getSignStr(Map<String, Object> params, String timestamp) {
        Map<String, Object> treeMap = new TreeMap<>();

        // 只添加非空字段
        params.forEach((k, v) -> {
            if (v != null && !v.toString().isEmpty()) {
                treeMap.put(k, v);
            }
        });

        String befSign = treeMap.entrySet().stream()
                .map(m -> m.getKey() + "=" + m.getValue())
                .collect(Collectors.joining("&"));

        String secret = "obl14qkucsl4ypzgtw6elh9ajjz1ble8";
        String befSignStr = befSign + timestamp + secret;

        // 拼接时间戳和密钥
        return befSignStr;
    }

    /**
     * 生成curl命令
     */
    private static String generateCurlCommand(String url, String body) {
        return String.format("curl -X POST '%s' \\\n" +
                "  -H 'Content-Type: application/json' \\\n" +
                "  -d '%s'", url, body);
    }

    /**
     * 完整测试示例
     */
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     网关加解密测试工具                    ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // 生成测试请求
        generateRequest();

        System.out.println("\n\n╔══════════════════════════════════════════╗");
        System.out.println("║     响应解析示例                          ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // 模拟响应（实际使用时，用真实的响应替换）
        String mockResponse = "{\"success\":true,\"message\":\"success\",\"errorcode\":\"0\",\"timestamp\":1761716073946,\"result\":\"15d05211577432c83318f8c3f03a29d1db7959772a36c5f3866799c3bfa184464e048a5dd007dd2cf3a2aa8289ba480bf223a559b57ba3db005f2ed30243564ffc26d38952e7d664f95a6164cd5a9ca939b99aa9f9cad584964538d4e7023ba26a80e2bd893660418bd7ee17f6ede0ce32521e51ce01f36b8a65136cdb5c51d317ef2ab27e022f974a71e9663936ee38ad1363ae0f4abb19e40d59e0ca9a5351cbfbf1fd6c46fdd47fb5da0acee53816b7dd5260686c2be016d9ac357a0f4169a12c7625e3f064ebf041883677668d00c06d4c127025029ad719cace3aae17fb0f6fe82ddca3b28daaf419300b4218903b02268f5861c43708e8fcb240135fbc6fd64341bb113806dfbd5feff1bcc85dea2fada5cb250e539db3eb284a8bc38e236960b61849b152fe7090953784709bd047103c0456a0beaafab6a660828fb5\"}";
        parseResponse(mockResponse);

        System.out.println("\n\n╔══════════════════════════════════════════╗");
        System.out.println("║     自定义测试                            ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println("修改 main 方法中的 businessData 来测试不同的数据");

        // 自定义测试数据示例
        System.out.println("\n========== 自定义测试数据示例 ==========");
        JSONObject customData = new JSONObject();
        customData.set("name", "张三");
        customData.set("idCard", "412125198812141547");
        System.out.println("自定义数据：" + customData.toString());

        long ts = System.currentTimeMillis();
        String customSign = generateSign(customData.toBean(TreeMap.class), String.valueOf(ts));
        String customEncrypted = sm4.encryptHex(customData.toString());

        System.out.println("加密后：" + customEncrypted);
        System.out.println("签名：" + customSign);
        System.out.println("时间戳：" + ts);

        JSONObject customRequestBody = new JSONObject();
        customRequestBody.set("data", customEncrypted);

        String customUrl = String.format("http://localhost:8080/webApi/test?ts=%s&sign=%s&appId=%s",
                ts, customSign, APP_ID);

        System.out.println("\nCurl命令：");
        System.out.println(generateCurlCommand(customUrl, customRequestBody.toString()));
    }
}
