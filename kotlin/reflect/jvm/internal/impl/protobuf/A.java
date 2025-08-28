package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.FilterInputStream;
import java.io.InputStream;

public final class a extends FilterInputStream {
    public int b;

    public a(InputStream inputStream0, int v) {
        super(inputStream0);
        this.b = v;
    }

    @Override
    public int available() {
        return Math.min(super.available(), this.b);
    }

    @Override
    public int read() {
        if(this.b <= 0) {
            return -1;
        }
        int v = super.read();
        if(v >= 0) {
            --this.b;
        }
        return v;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        int v2 = this.b;
        if(v2 <= 0) {
            return -1;
        }
        int v3 = super.read(arr_b, v, Math.min(v1, v2));
        if(v3 >= 0) {
            this.b -= v3;
        }
        return v3;
    }

    @Override
    public long skip(long v) {
        long v1 = super.skip(Math.min(v, this.b));
        if(v1 >= 0L) {
            this.b = (int)(((long)this.b) - v1);
        }
        return v1;
    }
}

