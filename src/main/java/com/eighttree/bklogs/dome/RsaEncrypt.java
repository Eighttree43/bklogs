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
    private final static String PUBLIC_KEY_STRING = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDVtCFvbCVniSaCt+LCAZw7RKALXRw3kXlIh79c1Kv+Jr/Pdr+hMt3oC6fs3NcFoeqxGGIwkIgjivVff3CYqle/oyZkkmByD+Jk25p0ae+xPBEWUumWa4JroA1XOeqVwhJd430wYZijg1HLST900lRkyOFWFt6T+s1H5ItPAuKEQQIDAQAB";

    private final static String PRIVATE_KEY_STRING = "MIICdwIBADANBgkqhkiG9w0BAQEFAASCAmEwggJdAgEAAoGBANW0IW9sJWeJJoK34sIBnDtEoAtdHDeReUiHv1zUq/4mv892v6Ey3egLp+zc1wWh6rEYYjCQiCOK9V9/cJiqV7+jJmSSYHIP4mTbmnRp77E8ERZS6ZZrgmugDVc56pXCEl3jfTBhmKODUctJP3TSVGTI4VYW3pP6zUfki08C4oRBAgMBAAECgYAH0ymqP8Z617MY9DdnAnzAUCSgEI+479MGDIUS7BfuyBJxO+2LryYgRKpTFPRWmMrUIzVtMSLwUjqRKERs1/KQg6MKI0hotYwkdfkrk0nhhWy1ZLbfJ1VZmuy8EBnm2PkNveFIrU4qVZLQuS9yMH7HUypSxjPivjmURF2ZFwCKZQJBAN7b2lf9OcnYPPy7dXARcoAnHeykxI5uuVJzL3MqVgpnjYlWao2dguzSzmHKd7ajN3BqVkLcER/J+VKTfzzsKVsCQQD1e76Az2VMPjcmNZAVxR/DiPH0F2M2h2q54hh3ofTydZMfwiX00fN9TaJCps32Eo+a7euJwp1fMUULvdXBKl+TAkEAtqXZPWP8iMEAuuGoTkD+ZqmojNo9fb6hhEGDEhAQlFZqWbTJf2codpAPNXaKxtTeCvQb3pAeOL9/532bOoMTIQJBANgPjAKvh8btU3jr199xWp2tYNen5gjOc18b4tEY2RC170IajXHHgHme5NupGMomWALSuWbMxdpM8Sp+cS7M7sUCQHSepTAQrnxWc6NOSf3WAYr4u2GrASy8UTftb3SKjZ26rh9Cf9bdS0Iug9gYQxn2KjaXCo+LWnZTnbTANqKr5o8=";

    public static void main(String[] args) {
//        genKeyPair();
        String s = "tenant1";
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
