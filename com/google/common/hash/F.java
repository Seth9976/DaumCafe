package com.google.common.hash;

import java.nio.ByteBuffer;

public final class f extends e {
    public final g a;
    public final h b;

    public f(h h0, int v) {
        super();
        this.b = h0;
        this.a = new g(v);  // 初始化器: Ljava/io/ByteArrayOutputStream;-><init>(I)V
    }

    @Override  // com.google.common.hash.e
    public s hash() {
        byte[] arr_b = this.a.a();
        int v = this.a.b();
        return this.b.hashBytes(arr_b, 0, v);
    }

    @Override  // com.google.common.hash.e
    public U putByte(byte b) {
        return this.putByte(b);
    }

    @Override  // com.google.common.hash.e
    public u putByte(byte b) {
        this.a.write(((int)b));
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putBytes(ByteBuffer byteBuffer0) {
        return this.putBytes(byteBuffer0);
    }

    @Override  // com.google.common.hash.e
    public U putBytes(byte[] arr_b, int v, int v1) {
        return this.putBytes(arr_b, v, v1);
    }

    @Override  // com.google.common.hash.e
    public u putBytes(ByteBuffer byteBuffer0) {
        this.a.c(byteBuffer0);
        return this;
    }

    @Override  // com.google.common.hash.e
    public u putBytes(byte[] arr_b, int v, int v1) {
        this.a.write(arr_b, v, v1);
        return this;
    }
}

