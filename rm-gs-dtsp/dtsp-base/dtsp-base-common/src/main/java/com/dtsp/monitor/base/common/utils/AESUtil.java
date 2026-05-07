package com.dtsp.monitor.base.common.utils;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.DatatypeConverter;

/**
 * AES加解密工具类
 *
 * @author xsj
 * @date 2023年07月24日 14:12
 **/
public class AESUtil {

    // 加密模式
    public static final String ALGORITHM = "AES/ECB/PKCS5Padding";
    private static final String AES_NAME = "AES";

    /*public static void main(String[] args) {

        String password = "admin";
        String encryptpassword = "H7PTPHbjRhpvUAmbZ7+Qbg==";
        String randomStr = "C4DW5R7o91HF5mSj";

        try{
            String encrypt = encrypt(password, randomStr);
            String dencrypt = dencrypt(encryptpassword, randomStr);
            System.out.println(encrypt);
            System.out.println(dencrypt);
        }catch (Exception e){
            e.printStackTrace();
        }
        
    }*/
    /**
     *
     * @author xsj
     * @date 2023/07/24 14:54
     * @param text 需要加密的内容（字符串）
     * @param key  加密的key
     * @return base64密文
     */
    public static String encrypt(String text,String key) throws Exception {
        try{
            // 创建AES加密算法实例(根据传入指定的秘钥进行加密)
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(), AES_NAME);

            // 初始化为加密模式，并将密钥注入到算法中
            cipher.init(Cipher.ENCRYPT_MODE, keySpec);

            // 将传入的文本加密
            byte[] encrypted = cipher.doFinal(text.getBytes());

            //生成密文
            // 将密文进行Base64编码，方便传输
            return DatatypeConverter.printBase64Binary(encrypted);
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    /**
     *
     * @author xsj
     * @date 2023/07/24 14:54
     * @param text base64的密文
     * @param key  解密的key
     * @return 原文（字符串）
     */
    public static String dencrypt(String text,String key) {
        try{
            // 创建AES解密算法实例
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(), AES_NAME);

            // 初始化为解密模式，并将密钥注入到算法中
            cipher.init(Cipher.DECRYPT_MODE, keySpec);

            // 将Base64编码的密文解码

            byte[] encrypted = DatatypeConverter.parseBase64Binary(text);

            // 解密
            byte[] decrypted = cipher.doFinal(encrypted);
            return new String(decrypted);
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
