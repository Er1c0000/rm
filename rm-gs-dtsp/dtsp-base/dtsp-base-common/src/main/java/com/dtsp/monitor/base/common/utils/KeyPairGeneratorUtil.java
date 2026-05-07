package com.dtsp.monitor.base.common.utils;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.asymmetric.RSA;

import java.io.FileWriter;
import java.io.IOException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyStoreException;
import java.security.PrivateKey;
import java.util.Base64;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/7/19 上午9:59
 * @Version 1.0
 */
public class KeyPairGeneratorUtil {

    /**
     * 获取私钥
     * @return
     */
    public static String  createRsaPrivateKey() {
        KeyPair keyPair = createRsaKey();
        String encodedKey = Base64.getEncoder()
                .encodeToString(keyPair.getPrivate().getEncoded());
        return encodedKey;
    }

    /**
     * 获取公钥
     * @return
     */
    public static String  createRsaPublicKey() {
        KeyPair keyPair = createRsaKey();
        String encodedKey = Base64.getEncoder()
                .encodeToString(keyPair.getPublic().getEncoded());
        return encodedKey;
    }

    /**
     * 获取密钥对
     * @return
     */
    public static KeyPair  createRsaKey() {
        KeyPair keyPair = SecureUtil.generateKeyPair("RSA", 4096, null);
        return keyPair;
    }

    public static void main(String[] args) throws KeyStoreException {
        // 生成RSA私钥
        RSA rsa = SecureUtil.rsa();

        // use hutool's SecureUtil API generate private key, public key
        KeyPair keyPair = SecureUtil.generateKeyPair("RSA", 4096, null);
        try {
            String privateKeyPath = "D:/private_key_hutool.pem";
            savePemFile(keyPair.getPrivate(), privateKeyPath);
            savePemFile(keyPair.getPublic(), "D:/public_key_hutool.pem");

            String privateKeyPassword = "123456";

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    private static void savePemFile(Key key, String filename)
            throws IOException {
        String encodedKey = Base64.getEncoder()
                .encodeToString(key.getEncoded());
        String keyType = (key instanceof PrivateKey) ? "PRIVATE KEY"
                : "PUBLIC KEY";

        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("-----BEGIN " + keyType + "-----\n");
            writer.write(encodedKey);
            writer.write("\n-----END " + keyType + "-----");
            writer.flush();
        }
    }

}
