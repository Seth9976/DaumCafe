package me.saket.telephoto.subsamplingimage.internal;

import java.io.InputStream;
import kotlin.jvm.internal.A;

public final class o extends InputStream {
    public final InputStream b;
    public int c;

    public o(InputStream inputStream0) {
        A.checkNotNullParameter(inputStream0, "delegate");
        super();
        this.b = inputStream0;
        this.c = 0x40000000;
    }

    @Override
    public int available() {
        return this.c;
    }

    @Override
    public void close() {
        this.b.close();
    }

    @Override
    public int read() {
        int v = this.b.read();
        if(v == -1) {
            this.c = 0;
        }
        return v;
    }

    @Override
    public int read(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "b");
        int v = this.b.read(arr_b);
        if(v == -1) {
            this.c = 0;
        }
        return v;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "b");
        int v2 = this.b.read(arr_b, v, v1);
        if(v2 == -1) {
            this.c = 0;
        }
        return v2;
    }

    @Override
    public long skip(long v) {
        return this.b.skip(v);
    }
}

