package top.rangming.dt.module.dt.util;

import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;import cn.hutool.crypto.symmetric.SM4;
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
//    public static void main(String[] args) {
//
//        // 1. 构建接口所需的业务参数（与JpStatusNotificationReqVO匹配）
//        JSONObject data = new JSONObject();
//        data.put("enrollId", "BM07311950812568747712512");
//        data.put("type", 2);
//        data.put("jpEnrollStatus", null);
//        data.put("jpSettlementStatus", 2);
//
//        // 2. 加密业务参数
//        String encryptHex = SM4Utils.encryptHex(data.toJSONString());
//
//        // 3. 解密验证
//        String decryptStr = SM4Utils.decryptStr(encryptHex);
//
//        // 4. 输出结果（供测试接口使用）
//        System.out.println("加密后的业务数据（encryptedData）：");
//        System.out.println(encryptHex);
//        System.out.println("\n解密后的原始数据：");
//        System.out.println(decryptStr);
//        System.out.println("\n请求头tenant-Id：165"); // 明文传递的租户ID
//
//    }

    public static void main(String[] args) {
        // 测试场景1：学员报名数据加密解密
        testEnrollDataEncryption();

        // 测试场景2：状态通知数据加密解密
        testStatusNotificationEncryption();
    }

    /**
     * 测试学员报名数据的加密解密
     */
    private static void testEnrollDataEncryption() {
        System.out.println("===== 学员报名数据加密测试 =====");

        // 1. 构建模拟的ShCustomerEnroll数据
        JSONObject enrollData = new JSONObject();
        enrollData.put("enrollId", "BM09121020812568747718888");
        enrollData.put("EsEnterpriseId", "255");
        enrollData.put("name", "JP推送学员");
        enrollData.put("idCard", "330102199203154567");
        enrollData.put("phone", "13900139000");
        enrollData.put("sex", 1);

        enrollData.put("transferFlag", "2");
        enrollData.put("amount", 6800.00);
        enrollData.put("busiType", "1");
        enrollData.put("trainType", "C2");
        enrollData.put("createTime", "2024-09-12 10:30:00");

        // 2. 加密业务参数
        String encryptHex = encryptHex(enrollData.toJSONString());

        // 3. 解密验证
        String decryptStr = decryptStr(encryptHex);

        // 4. 输出结果
        System.out.println("原始报名数据：");
        System.out.println(enrollData.toJSONString());
        System.out.println("\n加密后的业务数据（encryptedData）：");
        System.out.println(encryptHex);
        System.out.println("\n解密后的原始数据：");
        System.out.println(decryptStr);
        System.out.println("\n请求头tenant-Id：165");
        System.out.println("==============================\n");
    }

    /**
     * 测试状态通知数据的加密解密
     */
    private static void testStatusNotificationEncryption() {
        System.out.println("===== 状态通知数据加密测试 =====");

        // 1. 构建接口所需的业务参数（与JpStatusNotificationReqVO匹配）
        JSONObject data = new JSONObject();
        data.put("enrollId", "BM07311950812568747712512");
        data.put("type", 1);
        data.put("jpEnrollStatus", 4);
        data.put("jpSettlementStatus", null);
        data.put("operateTime", "2024-09-12 15:45:30");

        // 2. 加密业务参数
        String encryptHex = encryptHex(data.toJSONString());

        // 3. 解密验证
        String decryptStr = decryptStr(encryptHex);

        // 4. 输出结果（供测试接口使用）
        System.out.println("原始状态数据：");
        System.out.println(data.toJSONString());
        System.out.println("\n加密后的业务数据（encryptedData）：");
        System.out.println(encryptHex);
        System.out.println("\n解密后的原始数据：");
        System.out.println(decryptStr);
        System.out.println("\n请求头tenant-Id：165"); // 明文传递的租户ID
        System.out.println("==============================");
    }
}
