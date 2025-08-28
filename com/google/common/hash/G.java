package com.google.common.hash;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class g extends ByteArrayOutputStream {
    public final byte[] a() {
        return this.buf;
    }

    public final int b() {
        return this.count;
    }

    public final void c(ByteBuffer byteBuffer0) {
        int v = byteBuffer0.remaining();
        int v1 = this.count;
        byte[] arr_b = this.buf;
        if(v1 + v > arr_b.length) {
            this.buf = Arrays.copyOf(arr_b, v1 + v);
        }
        byteBuffer0.get(this.buf, this.count, v);
        this.count += v;
    }
}

