package com.station.lostfound.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * MD5加密工具类
 */
public class MD5Util {

    private MD5Util() {}

    /**
     * MD5加密
     * @param input 原始字符串
     * @return 加密后的字符串
     */
    public static String encrypt(String input) {
        if (input == null || input.isEmpty()) {
            return null;
        }
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b & 0xff));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5加密失败", e);
        }
    }

    /**
     * 验证密码
     * @param input 输入的密码
     * @param encrypted 加密后的密码
     * @return 是否匹配
     */
    public static boolean verify(String input, String encrypted) {
        return encrypt(input).equals(encrypted);
    }
}
