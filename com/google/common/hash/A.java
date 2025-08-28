package com.google.common.hash;

import com.google.common.base.j0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public abstract class a extends e {
    public final ByteBuffer a;

    public a() {
        super();
        this.a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
    }

    public abstract void a(byte arg1);

    public final void b(int v) {
        ByteBuffer byteBuffer0;
        try {
            byteBuffer0 = this.a;
            this.e(byteBuffer0.array(), 0, v);
        }
        catch(Throwable throwable0) {
            byteBuffer0.clear();
            throw throwable0;
        }
        byteBuffer0.clear();
    }

    public void c(ByteBuffer byteBuffer0) {
        if(byteBuffer0.hasArray()) {
            this.e(byteBuffer0.array(), byteBuffer0.position() + byteBuffer0.arrayOffset(), byteBuffer0.remaining());
            byteBuffer0.position(byteBuffer0.limit());
            return;
        }
        for(int v = byteBuffer0.remaining(); v > 0; --v) {
            this.a(byteBuffer0.get());
        }
    }

    public void d(byte[] arr_b) {
        this.e(arr_b, 0, arr_b.length);
    }

    public abstract void e(byte[] arg1, int arg2, int arg3);

    @Override  // com.google.common.hash.e
    public abstract s hash();

    @Override  // com.google.common.hash.e
    public U putByte(byte b) {
        return this.putByte(b);
    }

    @Override  // com.google.common.hash.e
    public u putByte(byte b) {
        this.a(b);
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putBytes(ByteBuffer byteBuffer0) {
        return this.putBytes(byteBuffer0);
    }

    @Override  // com.google.common.hash.e
    public U putBytes(byte[] arr_b) {
        return this.putBytes(arr_b);
    }

    @Override  // com.google.common.hash.e
    public U putBytes(byte[] arr_b, int v, int v1) {
        return this.putBytes(arr_b, v, v1);
    }

    @Override  // com.google.common.hash.e
    public u putBytes(ByteBuffer byteBuffer0) {
        this.c(byteBuffer0);
        return this;
    }

    @Override  // com.google.common.hash.e
    public u putBytes(byte[] arr_b) {
        j0.checkNotNull(arr_b);
        this.d(arr_b);
        return this;
    }

    @Override  // com.google.common.hash.e
    public u putBytes(byte[] arr_b, int v, int v1) {
        j0.checkPositionIndexes(v, v + v1, arr_b.length);
        this.e(arr_b, v, v1);
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putChar(char c) {
        return this.putChar(c);
    }

    @Override  // com.google.common.hash.e
    public u putChar(char c) {
        this.a.putChar(c);
        this.b(2);
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putInt(int v) {
        return this.putInt(v);
    }

    @Override  // com.google.common.hash.e
    public u putInt(int v) {
        this.a.putInt(v);
        this.b(4);
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putLong(long v) {
        return this.putLong(v);
    }

    @Override  // com.google.common.hash.e
    public u putLong(long v) {
        this.a.putLong(v);
        this.b(8);
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putShort(short v) {
        return this.putShort(v);
    }

    @Override  // com.google.common.hash.e
    public u putShort(short v) {
        this.a.putShort(v);
        this.b(2);
        return this;
    }
}

