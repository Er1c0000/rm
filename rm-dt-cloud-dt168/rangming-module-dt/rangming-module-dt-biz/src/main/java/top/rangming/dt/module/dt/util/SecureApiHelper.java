package top.rangming.dt.module.dt.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.engines.SM4Engine;
import org.bouncycastle.crypto.paddings.PKCS7Padding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import javax.xml.bind.DatatypeConverter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.Security;
import java.util.*;

public class SecureApiHelper {

    private static final String KEY = "0sc6bucnym7kl00m74bslrqdts0c1jol";
    private static final String SECRET = "rnrmsxjtlxwbeieu";
    private static final RestTemplate restTemplate = new RestTemplate();
    private static final ObjectMapper objectMapper = new ObjectMapper();

    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    // 对外 POST 接口（返回解密后的 data）
    public static String doPost(String url, String jsonBody) {
        try {
            Map<String, String> paramMap = buildRequestParams(jsonBody);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(paramMap, headers);

            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, String.class);
            return decryptResponseDataOnly(response.getBody());
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\":\"POST请求异常: " + e.getMessage() + "\"}";
        }
    }
    // 在 SecureApiHelper 类中添加此方法
    public static String getRawResponse(String url, String jsonBody) {
        try {
            Map<String, String> paramMap = buildRequestParams(jsonBody);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(paramMap, headers);

            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, requestEntity, String.class);
            return response.getBody(); // 返回原始响应，不进行解密
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\":\"GET请求异常: " + e.getMessage() + "\"}";
        }
    }
    // 对外 GET 接口（返回解密后的 data）
    public static String doGet(String url, String jsonBody) {
        try {
            Map<String, String> paramMap = buildRequestParams(jsonBody);
            StringBuilder urlBuilder = new StringBuilder(url);
            urlBuilder.append(url.contains("?") ? "&" : "?");

            for (Map.Entry<String, String> entry : paramMap.entrySet()) {
                urlBuilder.append(entry.getKey())
                        .append("=")
                        .append(entry.getValue())
                        .append("&");
            }
            urlBuilder.deleteCharAt(urlBuilder.length() - 1); // 删除最后一个 &

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

            ResponseEntity<String> response = restTemplate.exchange(urlBuilder.toString(), HttpMethod.GET, requestEntity, String.class);
            return decryptResponseDataOnly(response.getBody());
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\":\"GET请求异常: " + e.getMessage() + "\"}";
        }
    }

    // 构建请求参数（加密 + 签名）
    private static Map<String, String> buildRequestParams(String jsonBody) throws Exception {
        String timestamp = String.valueOf(System.currentTimeMillis() / 1000);
        String nonce = UUID.randomUUID().toString().replaceAll("-", "").substring(0, 10);
        String data = encryptSM4(jsonBody, SECRET);
        String sign = generateSign(KEY, timestamp, nonce, data);

        Map<String, String> paramMap = new HashMap<>();
        paramMap.put("timestamp", timestamp);
        paramMap.put("nonce", nonce);
        paramMap.put("sign", sign);
        paramMap.put("data", data);
        return paramMap;
    }

    // 加密 SM4
    private static String encryptSM4(String plainText, String key) throws Exception {
        byte[] input = plainText.getBytes(StandardCharsets.UTF_8);
        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);

        PaddedBufferedBlockCipher cipher = new PaddedBufferedBlockCipher(new SM4Engine(), new PKCS7Padding());
        CipherParameters params = new KeyParameter(keyBytes);
        cipher.init(true, params);

        byte[] output = new byte[cipher.getOutputSize(input.length)];
        int len = cipher.processBytes(input, 0, input.length, output, 0);
        len += cipher.doFinal(output, len);

        return DatatypeConverter.printHexBinary(Arrays.copyOf(output, len)).toLowerCase();
    }

    // 解密 SM4
    private static String decryptSM4(String cipherTextHex, String key) throws Exception {
        byte[] input = DatatypeConverter.parseHexBinary(cipherTextHex);
        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);

        PaddedBufferedBlockCipher cipher = new PaddedBufferedBlockCipher(new SM4Engine(), new PKCS7Padding());
        CipherParameters params = new KeyParameter(keyBytes);
        cipher.init(false, params);

        byte[] output = new byte[cipher.getOutputSize(input.length)];
        int len = cipher.processBytes(input, 0, input.length, output, 0);
        len += cipher.doFinal(output, len);

        return new String(output, 0, len, StandardCharsets.UTF_8);
    }

    // 生成签名
    private static String generateSign(String key, String timestamp, String nonce, String data) throws Exception {
        Map<String, String> paramMap = new TreeMap<>();
        paramMap.put("data", data);
        paramMap.put("key", key);
        paramMap.put("nonce", nonce);
        paramMap.put("timestamp", timestamp);

        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : paramMap.entrySet()) {
            if (sb.length() > 0) sb.append("&");
            sb.append(entry.getKey()).append("=").append(entry.getValue());
        }

        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(sb.toString().getBytes(StandardCharsets.UTF_8));
        return DatatypeConverter.printHexBinary(digest).toLowerCase();
    }

    // 只返回解密后的 data 字段
    private static String decryptResponseDataOnly(String responseBody) {
        try {
            Map<String, Object> responseMap = objectMapper.readValue(responseBody, Map.class);
            Object data = responseMap.get("data");

            if (data != null && data instanceof String) {
                return decryptSM4((String) data, SECRET);
            }
            return "{\"error\":\"响应中无 data 字段\"}";
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\":\"响应解密失败: " + e.getMessage() + "\"}";
        }
    }
}
