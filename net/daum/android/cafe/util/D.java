package net.daum.android.cafe.util;

import bc.a;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.daum.android.cafe.log.Logger.Tag;

public final class d {
    public final SecretKeySpec a;
    public final IvParameterSpec b;
    public final Cipher c;

    public d(String s) {
        super();
        this.a = new SecretKeySpec(s.getBytes(), "AES");
        this.b = new IvParameterSpec("0123456789012345".getBytes());
        try {
            this.c = Cipher.getInstance("AES/CFB8/NoPadding");
        }
        catch(NoSuchAlgorithmException | NoSuchPaddingException noSuchAlgorithmException0) {
            a.e(noSuchAlgorithmException0);
        }
    }

    public String decrypt(String s) {
        byte[] arr_b1;
        try {
            Cipher cipher0 = this.c;
            __monitor_enter(cipher0);
            try {
                this.c.init(2, this.a, this.b);
                Cipher cipher1 = this.c;
                char[] arr_c = s.toCharArray();
                if((arr_c.length & 1) != 0) {
                    throw new IllegalArgumentException("Odd number of characters.");
                }
                byte[] arr_b = new byte[arr_c.length >> 1];
                int v = 0;
                for(int v1 = 0; v < arr_c.length; ++v1) {
                    int v2 = c.a(arr_c[v], v);
                    int v3 = c.a(arr_c[v + 1], v + 1);
                    v += 2;
                    arr_b[v1] = (byte)((v2 << 4 | v3) & 0xFF);
                }
                arr_b1 = cipher1.doFinal(arr_b);
            }
            catch(Throwable throwable0) {
                __monitor_exit(cipher0);
                throw throwable0;
            }
            __monitor_exit(cipher0);
            return new String(arr_b1);
        }
        catch(Exception exception0) {
            a.e(Logger.Tag.CIPHER, exception0);
            return s;
        }
    }

    public String encrypt(String s) {
        byte[] arr_b;
        try {
            Cipher cipher0 = this.c;
            __monitor_enter(cipher0);
            try {
                this.c.init(1, this.a, this.b);
                arr_b = this.c.doFinal(s.getBytes());
            }
            catch(Throwable throwable0) {
                __monitor_exit(cipher0);
                throw throwable0;
            }
            __monitor_exit(cipher0);
            char[] arr_c = new char[arr_b.length << 1];
            int v1 = 0;
            for(int v = 0; v < arr_b.length; ++v) {
                int v2 = v1 + 1;
                int v3 = arr_b[v];
                arr_c[v1] = c.a[(v3 & 0xF0) >>> 4];
                v1 += 2;
                arr_c[v2] = c.a[v3 & 15];
            }
            return new String(arr_c);
        }
        catch(Exception exception0) {
            a.e(Logger.Tag.CIPHER, exception0);
            return s;
        }
    }
}

