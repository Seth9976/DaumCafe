package com.bumptech.glide.load.data;

import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.bitmap_recycle.l;
import java.io.OutputStream;
import jeb.synthetic.TWR;

public final class c extends OutputStream {
    public final OutputStream b;
    public byte[] c;
    public final b d;
    public int e;

    public c(OutputStream outputStream0, b b0) {
        super();
        this.b = outputStream0;
        this.d = b0;
        this.c = (byte[])((l)b0).get(0x10000, byte[].class);
    }

    @Override
    public void close() {
        OutputStream outputStream0;
        try {
            outputStream0 = this.b;
            this.flush();
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(outputStream0, throwable0);
            throw throwable0;
        }
        outputStream0.close();
        byte[] arr_b = this.c;
        if(arr_b != null) {
            ((l)this.d).put(arr_b);
            this.c = null;
        }
    }

    @Override
    public void flush() {
        int v = this.e;
        OutputStream outputStream0 = this.b;
        if(v > 0) {
            outputStream0.write(this.c, 0, v);
            this.e = 0;
        }
        outputStream0.flush();
    }

    @Override
    public void write(int v) {
        byte[] arr_b = this.c;
        int v1 = this.e;
        this.e = v1 + 1;
        arr_b[v1] = (byte)v;
        if(v1 + 1 == arr_b.length && v1 + 1 > 0) {
            this.b.write(arr_b, 0, v1 + 1);
            this.e = 0;
        }
    }

    @Override
    public void write(byte[] arr_b) {
        this.write(arr_b, 0, arr_b.length);
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        int v2 = 0;
        do {
            int v3 = v1 - v2;
            int v4 = v + v2;
            int v5 = this.e;
            OutputStream outputStream0 = this.b;
            if(v5 == 0 && v3 >= this.c.length) {
                outputStream0.write(arr_b, v4, v3);
                return;
            }
            int v6 = Math.min(v3, this.c.length - v5);
            System.arraycopy(arr_b, v4, this.c, this.e, v6);
            int v7 = this.e + v6;
            this.e = v7;
            v2 += v6;
            byte[] arr_b1 = this.c;
            if(v7 == arr_b1.length && v7 > 0) {
                outputStream0.write(arr_b1, 0, v7);
                this.e = 0;
            }
        }
        while(v2 < v1);
    }
}

