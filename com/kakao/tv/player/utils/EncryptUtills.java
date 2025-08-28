package com.kakao.tv.player.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class EncryptUtills {
    public EncryptUtills() {
        super();
    }

    private static String bytesToHex(byte[] arr_b) {
        StringBuffer stringBuffer0 = new StringBuffer();
        for(int v = 0; v < arr_b.length; ++v) {
            stringBuffer0.append(Integer.toString((arr_b[v] & 0xFF) + 0x100, 16).substring(1));
        }
        return stringBuffer0.toString();
    }

    public static String encrypt(String s, String s1) {
        if(s == null) {
            return null;
        }
        try {
            MessageDigest messageDigest0 = MessageDigest.getInstance(s1);
            messageDigest0.reset();
            messageDigest0.update(s.getBytes());
            return EncryptUtills.bytesToHex(messageDigest0.digest());
        }
        catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
            PlayerLog.e(noSuchAlgorithmException0);
            throw new RuntimeException(noSuchAlgorithmException0);
        }
    }
}

