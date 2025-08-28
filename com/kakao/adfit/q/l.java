package com.kakao.adfit.q;

import java.io.ByteArrayOutputStream;

public class l extends ByteArrayOutputStream {
    private final c a;

    public l(c c0, int v) {
        super();
        this.a = c0;
        this.buf = c0.a(Math.max(v, 0x100));
    }

    private void a(int v) {
        int v1 = this.count + v;
        if(v1 <= this.buf.length) {
            return;
        }
        byte[] arr_b = this.a.a(v1 * 2);
        System.arraycopy(this.buf, 0, arr_b, 0, this.count);
        this.a.a(this.buf);
        this.buf = arr_b;
    }

    @Override
    public void close() {
        this.a.a(this.buf);
        this.buf = null;
        super.close();
    }

    @Override
    public void finalize() {
        this.a.a(this.buf);
    }

    @Override
    public void write(int v) {
        __monitor_enter(this);
        try {
            this.a(1);
            super.write(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        __monitor_enter(this);
        try {
            this.a(v1);
            super.write(arr_b, v, v1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

