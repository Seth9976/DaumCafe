package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import h4.N;
import h4.i;
import h4.j;
import h4.k;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class a implements i {
    public final i a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public a(i i0, byte[] arr_b, byte[] arr_b1) {
        super();
        this.a = i0;
        this.b = arr_b;
        this.c = arr_b1;
    }

    @Override  // h4.i
    public final void addTransferListener(N n0) {
        this.a.addTransferListener(n0);
    }

    @Override  // h4.i
    public void close() {
        if(this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override  // h4.i
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override  // h4.i
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override  // h4.i
    public final long open(k k0) {
        Cipher cipher0;
        try {
            cipher0 = Cipher.getInstance("AES/CBC/PKCS7Padding");
        }
        catch(NoSuchAlgorithmException | NoSuchPaddingException noSuchAlgorithmException0) {
            throw new RuntimeException(noSuchAlgorithmException0);
        }
        SecretKeySpec secretKeySpec0 = new SecretKeySpec(this.b, "AES");
        IvParameterSpec ivParameterSpec0 = new IvParameterSpec(this.c);
        try {
            cipher0.init(2, secretKeySpec0, ivParameterSpec0);
        }
        catch(InvalidKeyException | InvalidAlgorithmParameterException invalidKeyException0) {
            throw new RuntimeException(invalidKeyException0);
        }
        j j0 = new j(this.a, k0);
        this.d = new CipherInputStream(j0, cipher0);
        j0.open();
        return -1L;
    }

    @Override  // h4.i
    public final int read(byte[] arr_b, int v, int v1) {
        j4.a.checkNotNull(this.d);
        int v2 = this.d.read(arr_b, v, v1);
        return v2 >= 0 ? v2 : -1;
    }
}

