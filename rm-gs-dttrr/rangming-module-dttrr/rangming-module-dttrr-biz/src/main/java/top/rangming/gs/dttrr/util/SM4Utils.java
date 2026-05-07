package top.rangming.gs.dttrr.util;

import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import com.alibaba.fastjson.JSONObject;

import java.nio.charset.StandardCharsets;

public class SM4Utils {

    public static String encryptHex(String data) {
        String secret = "rnrmsxjtlxwbeieu";
        SymmetricCrypto sm4 = new SM4(Mode.ECB, Padding.PKCS5Padding, secret.getBytes(StandardCharsets.UTF_8));
        String encryptData = sm4.encryptHex(data);
        return encryptData;
    }

    public static String decryptStr(String data) {
        String secret = "rnrmsxjtlxwbeieu";
        SymmetricCrypto sm4 = new SM4(Mode.ECB, Padding.PKCS5Padding, secret.getBytes(StandardCharsets.UTF_8));
        String decrData = sm4.decryptStr(data);
        return decrData;
    }

    //    public static void main(String[] args) {
//        JSONObject data = new JSONObject();
//        data.put("name","测试");
//        data.put("idcard","340121199901165811");
//        data.put("phone","17718172853");
//        data.put("suppId",541);
//        data.put("productId",225);
//        data.put("amount",0.3);
//        String encryptHex = encryptHex(data.toJSONString());
//        String decryptStr = decryptStr(encryptHex);
//        System.out.println(encryptHex);
//        System.out.println(decryptStr);
//    }
    public static void main(String[] args) {

        // 1. 构建接口所需的业务参数（与JpStatusNotificationReqVO匹配）
        JSONObject data = new JSONObject();
        data.put("enrollId", "BM07311950812568747712512");
        data.put("type", 1);
        data.put("jpEnrollStatus", 3);
        data.put("jpSettlementStatus", null);

        // 2. 加密业务参数
        String encryptHex = SM4Utils.encryptHex(data.toJSONString());

        // 3. 解密验证
        String decryptStr = SM4Utils.decryptStr(encryptHex);

        // 4. 输出结果（供测试接口使用）
        System.out.println("加密后的业务数据（encryptedData）：");
        System.out.println(encryptHex);
        System.out.println("\n解密后的原始数据：");
        System.out.println(decryptStr);
        System.out.println("\n请求头tenant-Id：165"); // 明文传递的租户ID

    }
}
