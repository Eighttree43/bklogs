package com.eighttree.bklogs.dome;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/**
 * RSA加密
 *
 * @author zhangzihang
 * @since 2023-09-20 13:59
 */
@Slf4j
public class RsaEncrypt {
    private final static String PUBLIC_KEY_STRING = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCURks4/zmsEvMFXKLKJXIrpSTx1ks9xPgkxUSGOAj+UGsD01e6Eoycgn/PvswutStfWEF/bh1aypQFUQxU/4aY14taYV9QyDkQApB5ZHrKZToynS7hJYLqhZuYszshnY/HYeIe47NwU8GoSIMAnhMfm5zFLN4+Y+vDf0+IvNwM+wIDAQAB";

    private final static String PRIVATE_KEY_STRING = "MIICdQIBADANBgkqhkiG9w0BAQEFAASCAl8wggJbAgEAAoGBAJRGSzj/OawS8wVcosolciulJPHWSz3E+CTFRIY4CP5QawPTV7oSjJyCf8++zC61K19YQX9uHVrKlAVRDFT/hpjXi1phX1DIORACkHlkesplOjKdLuElguqFm5izOyGdj8dh4h7js3BTwahIgwCeEx+bnMUs3j5j68N/T4i83Az7AgMBAAECgYACY5+Sq4oiW6vOyk9VMoVEbsTJoMpVlHbrIMKZ5w0+C82tohonxWS+oNuuXUSs+/5W6vUjOIMAk4MPEt8//14L0iH0A/DRewP8UkrUKB7Ff5OLHKEO9XrJHae3eLbb0hRLig4ZVTBpO3EqWRPRdvntN+juwID4JOyaQoTrc8dOAQJBANEVDoEySyrGyNCB13qDfUGvLNuEyTElceGAgRZUT6G3Do3LaU/yn0cKEElOVpbP3voftHQYE7mwhTXqw/YwShMCQQC1jBQk0n7eD4ec7gntIouZl/JSG6XifNeQgpOhL2r38JJwyE/ue2GR9EAuMhvGcMfxc7FX3zjAWniucOWTlA55AkBUHYKOW6t99CdKK1KDSW8VA+KqFgvTJ9te+5HzZ8v5pWnHhfRCY7vMmrHerBON7Ocp/aNdqWoWJHwTKvXXj6ndAkBqmoWdlaj/lhjo0nIrt/RHTYzyH+AJnYsrBTHRHTnvu2kSJt2gyPxjKwyg07WxkbomkuvZEG+Pq9BfhlWYkgDpAkBey8QRyLw4LYdP35bntS8rrlJegLIzNyUOZQ8Nr/3xcpAwHJENox9DwCej5MrAQWxlo04QjaBSBkf857Ufpk/r";

    public static void main(String[] args) {
//        genKeyPair();
        String s = "miniapp!@#QWE";
        try {
            String s1 = encrypt(s, PUBLIC_KEY_STRING);
            log.info("加密后：{}", s1);
            log.info("解密后：{}", decrypt(s1, PRIVATE_KEY_STRING));
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

    }


    /**
     * 生成公钥、私钥
     */
    private static void genKeyPair() {
        // KeyPairGenerator类用于生成公钥和私钥对，基于RSA算法生成对象
        try {
            KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance("RSA");
            // 初始化密钥对生成器，密钥大小为96-1024位
            keyPairGen.initialize(1024, new SecureRandom());
            // 生成一个密钥对，保存在keyPair中
            KeyPair keyPair = keyPairGen.generateKeyPair();
            RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();   // 得到私钥
            RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();  // 得到公钥
            // 得到公钥字符串
            String publicKeyString = new String(Base64.encodeBase64(publicKey.getEncoded()));
            // 得到私钥字符串
            String privateKeyString = new String(Base64.encodeBase64((privateKey.getEncoded())));

            log.info("公钥为：{}", publicKeyString);
            log.info("私钥为：{}", privateKeyString);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

    }

    /**
     * 加密
     *
     * @param str       待加密字符串
     * @param publicKey 加密公钥
     * @return 加密字符串
     * @throws Exception e
     */
    public static String encrypt(String str, String publicKey) throws Exception {
        //base64编码的公钥
        byte[] decoded = Base64.decodeBase64(publicKey);
        RSAPublicKey pubKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decoded));
        //RSA加密
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, pubKey);
        return Base64.encodeBase64String(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)));
    }

    /**
     * 解密
     *
     * @param str        待解密字符串
     * @param privateKey 解密公钥
     * @return 解密字符串
     * @throws Exception e
     */
    public static String decrypt(String str, String privateKey) throws Exception {
        //64位解码加密后的字符串
        byte[] inputByte = Base64.decodeBase64(str.getBytes(StandardCharsets.UTF_8));
        //base64编码的私钥
        byte[] decoded = Base64.decodeBase64(privateKey);
        RSAPrivateKey priKey = (RSAPrivateKey) KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(decoded));
        //RSA解密
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, priKey);
        return new String(cipher.doFinal(inputByte));
    }
}
