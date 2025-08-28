package com.kakao.adfit.n;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.text.e;

public class c0 implements Closeable {
    private final InputStream a;
    private final Charset b;
    private byte[] c;
    private int d;
    private int e;

    public c0(InputStream inputStream0, int v, Charset charset0) {
        super();
        if(inputStream0 == null) {
            throw new NullPointerException("in == null");
        }
        if(charset0 == null) {
            throw new NullPointerException("charset == null");
        }
        if(v < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if(!charset0.equals(e.US_ASCII) && !charset0.equals(e.UTF_8) && !charset0.equals(e.ISO_8859_1)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.a = inputStream0;
        this.b = charset0;
        this.c = new byte[v];
    }

    public c0(InputStream inputStream0, Charset charset0) {
        this(inputStream0, 0x2000, charset0);
    }

    private void a() {
        int v = this.a.read(this.c, 0, this.c.length);
        if(v == -1) {
            throw new EOFException();
        }
        this.d = 0;
        this.e = v;
    }

    public boolean b() {
        return this.e == -1;
    }

    public String c() {
        class a extends ByteArrayOutputStream {
            final c0 a;

            public a(c0 c00, int v) {
                this.a = c00;
                super(v);
            }

            @Override
            public String toString() {
                return new String(this.buf, 0, (this.count <= 0 || this.buf[this.count - 1] != 13 ? this.count : this.count - 1), this.a.b);
            }
        }

        String s;
        int v4;
        int v1;
        a c0$a0;
        int v;
        InputStream inputStream0 = this.a;
        __monitor_enter(inputStream0);
        try {
            if(this.c == null) {
                throw new IOException("LineReader is closed");
            }
            if(this.d >= this.e) {
                this.a();
            }
            v = this.d;
            while(true) {
            label_7:
                if(v == this.e) {
                    c0$a0 = new a(this, this.e - this.d + 80);
                    do {
                        c0$a0.write(this.c, this.d, this.e - this.d);
                        this.e = -1;
                        this.a();
                        v1 = this.d;
                    label_13:
                    }
                    while(v1 == this.e);
                    byte[] arr_b = this.c;
                    if(arr_b[v1] != 10) {
                        ++v1;
                        goto label_13;
                    }
                    int v2 = this.d;
                    if(v1 != v2) {
                        c0$a0.write(arr_b, v2, v1 - v2);
                    }
                    this.d = v1 + 1;
                    break;
                }
                goto label_24;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(inputStream0);
            throw throwable0;
        }
        __monitor_exit(inputStream0);
        return c0$a0.toString();
        try {
        label_24:
            byte[] arr_b1 = this.c;
            if(arr_b1[v] != 10) {
                ++v;
                goto label_7;
            }
            int v3 = this.d;
            if(v == v3) {
                v4 = v;
            }
            else {
                v4 = v - 1;
                if(arr_b1[v4] != 13) {
                    v4 = v;
                }
            }
            s = new String(arr_b1, v3, v4 - v3, this.b);
            this.d = v + 1;
        }
        catch(Throwable throwable0) {
            __monitor_exit(inputStream0);
            throw throwable0;
        }
        __monitor_exit(inputStream0);
        return s;
    }

    @Override
    public void close() {
        InputStream inputStream0 = this.a;
        __monitor_enter(inputStream0);
        try {
            if(this.c != null) {
                this.c = null;
                this.a.close();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(inputStream0);
            throw throwable0;
        }
        __monitor_exit(inputStream0);
    }
}

