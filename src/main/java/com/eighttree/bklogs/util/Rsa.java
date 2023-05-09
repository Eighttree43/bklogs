package com.eighttree.bklogs.util;

import cn.hutool.crypto.SecureUtil;

import java.security.KeyPair;

/**
 * Rsa 类
 *
 * @author Eighttree
 * @since 2023/5/8 16:34
 */
public class Rsa {
    public static KeyPair generateKey() {
        return SecureUtil.generateKeyPair("RSA");
    }

    public static String encryptionRsa() {
        SecureUtil.rsa();
        return "";
    }

    public static void main(String[] args) {
        KeyPair kp = generateKey();
        System.out.println(kp.getPrivate().getAlgorithm());
        System.out.println();
        System.out.println(kp.getPublic());
    }
}
