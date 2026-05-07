package top.rangming.nrv.module.nrv.admin.util.qr;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.net.ssl.HttpsURLConnection;
import java.io.*;
import java.net.URL;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Component
public class WXMiniAppQR {

    @Value("${rangming.MiniApp.APPID}")
    private String APPID;
    @Value("${rangming.MiniApp.SECRET}")
    private String SECRET;

    public String getAccessToken() throws IOException {
        String tokenUrl = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid="
                + APPID + "&secret=" + SECRET;

        URL url = new URL(tokenUrl);
        HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        try (InputStream is = conn.getInputStream();
             BufferedReader br = new BufferedReader(new InputStreamReader(is, "utf-8"))) {
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            JsonObject json = JsonParser.parseString(response.toString()).getAsJsonObject();
            if (json.has("access_token")) {
                return json.get("access_token").getAsString();
            } else {
                throw new IOException("获取 access_token 失败: " + json.toString());
            }
        }
    }

    // 生成小程序码并保存图片
    public InputStream generateQRCode(String accessToken, String pagePath, String queryParam) throws IOException {
        String apiUrl = "https://api.weixin.qq.com/wxa/getwxacodeunlimit?access_token=" + accessToken;
        URL url = new URL(apiUrl);
        HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");

        Map<String, Object> queryMap = new HashMap<>();
        queryMap.put("page", pagePath);
        String encodedQuery = Base64.getEncoder().encodeToString(queryParam.getBytes());
        queryMap.put("scene", encodedQuery);
        queryMap.put("check_path", false);

        String jsonBody = new ObjectMapper().writeValueAsString(queryMap);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(jsonBody.getBytes("utf-8"));
        }
        return conn.getInputStream();
    }
}
