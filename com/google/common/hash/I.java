package com.google.common.hash;

import com.google.common.base.j0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public abstract class i extends e {
    public final ByteBuffer a;
    public final int b;
    public final int c;

    public i(int v) {
        super();
        j0.checkArgument(v % v == 0);
        this.a = ByteBuffer.allocate(v + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.b = v;
        this.c = v;
    }

    public abstract s a();

    public final void b() {
        ByteBuffer byteBuffer0 = this.a;
        byteBuffer0.flip();
        while(byteBuffer0.remaining() >= this.c) {
            this.d(byteBuffer0);
        }
        byteBuffer0.compact();
    }

    public final void c() {
        if(this.a.remaining() < 8) {
            this.b();
        }
    }

    public abstract void d(ByteBuffer arg1);

    public abstract void e(ByteBuffer arg1);

    public final void f(ByteBuffer byteBuffer0) {
        ByteBuffer byteBuffer1 = this.a;
        if(byteBuffer0.remaining() <= byteBuffer1.remaining()) {
            byteBuffer1.put(byteBuffer0);
            this.c();
            return;
        }
        int v = this.b - byteBuffer1.position();
        for(int v1 = 0; v1 < v; ++v1) {
            byteBuffer1.put(byteBuffer0.get());
        }
        this.b();
        while(byteBuffer0.remaining() >= this.c) {
            this.d(byteBuffer0);
        }
        byteBuffer1.put(byteBuffer0);
    }

    @Override  // com.google.common.hash.e
    public final s hash() {
        this.b();
        ByteBuffer byteBuffer0 = this.a;
        byteBuffer0.flip();
        if(byteBuffer0.remaining() > 0) {
            this.e(byteBuffer0);
            byteBuffer0.position(byteBuffer0.limit());
        }
        return this.a();
    }

    @Override  // com.google.common.hash.e
    public U putByte(byte b) {
        return this.putByte(b);
    }

    @Override  // com.google.common.hash.e
    public final u putByte(byte b) {
        this.a.put(b);
        this.c();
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
    public final u putBytes(ByteBuffer byteBuffer0) {
        ByteOrder byteOrder0 = byteBuffer0.order();
        try {
            byteBuffer0.order(ByteOrder.LITTLE_ENDIAN);
            this.f(byteBuffer0);
        }
        catch(Throwable throwable0) {
            byteBuffer0.order(byteOrder0);
            throw throwable0;
        }
        byteBuffer0.order(byteOrder0);
        return this;
    }

    @Override  // com.google.common.hash.e
    public final u putBytes(byte[] arr_b, int v, int v1) {
        this.f(ByteBuffer.wrap(arr_b, v, v1).order(ByteOrder.LITTLE_ENDIAN));
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putChar(char c) {
        return this.putChar(c);
    }

    @Override  // com.google.common.hash.e
    public final u putChar(char c) {
        this.a.putChar(c);
        this.c();
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putInt(int v) {
        return this.putInt(v);
    }

    @Override  // com.google.common.hash.e
    public final u putInt(int v) {
        this.a.putInt(v);
        this.c();
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putLong(long v) {
        return this.putLong(v);
    }

    @Override  // com.google.common.hash.e
    public final u putLong(long v) {
        this.a.putLong(v);
        this.c();
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putShort(short v) {
        return this.putShort(v);
    }

    @Override  // com.google.common.hash.e
    public final u putShort(short v) {
        this.a.putShort(v);
        this.c();
        return this;
    }
}

