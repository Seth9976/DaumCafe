package com.google.common.hash;

import com.google.common.base.j0;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public abstract class e implements u {
    @Override  // com.google.common.hash.u
    public abstract s hash();

    @Override  // com.google.common.hash.u
    public U putBoolean(boolean z) {
        return this.putBoolean(z);
    }

    @Override  // com.google.common.hash.u
    public final u putBoolean(boolean z) {
        return this.putByte(((byte)z));
    }

    @Override  // com.google.common.hash.u
    public U putByte(byte b) {
        return u.super.putByte(b);
    }

    @Override  // com.google.common.hash.u
    public abstract u putByte(byte arg1);

    @Override  // com.google.common.hash.u
    public U putBytes(ByteBuffer byteBuffer0) {
        return this.putBytes(byteBuffer0);
    }

    @Override  // com.google.common.hash.u
    public U putBytes(byte[] arr_b) {
        return this.putBytes(arr_b);
    }

    @Override  // com.google.common.hash.u
    public U putBytes(byte[] arr_b, int v, int v1) {
        return this.putBytes(arr_b, v, v1);
    }

    @Override  // com.google.common.hash.u
    public u putBytes(ByteBuffer byteBuffer0) {
        if(byteBuffer0.hasArray()) {
            this.putBytes(byteBuffer0.array(), byteBuffer0.position() + byteBuffer0.arrayOffset(), byteBuffer0.remaining());
            byteBuffer0.position(byteBuffer0.limit());
            return this;
        }
        for(int v = byteBuffer0.remaining(); v > 0; --v) {
            this.putByte(byteBuffer0.get());
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public u putBytes(byte[] arr_b) {
        return this.putBytes(arr_b, 0, arr_b.length);
    }

    @Override  // com.google.common.hash.u
    public u putBytes(byte[] arr_b, int v, int v1) {
        j0.checkPositionIndexes(v, v + v1, arr_b.length);
        for(int v2 = 0; v2 < v1; ++v2) {
            this.putByte(arr_b[v + v2]);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putChar(char c) {
        return this.putChar(c);
    }

    @Override  // com.google.common.hash.u
    public u putChar(char c) {
        this.putByte(((byte)c));
        this.putByte(((byte)(c >>> 8)));
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putDouble(double f) {
        return this.putDouble(f);
    }

    @Override  // com.google.common.hash.u
    public final u putDouble(double f) {
        return this.putLong(Double.doubleToRawLongBits(f));
    }

    @Override  // com.google.common.hash.u
    public U putFloat(float f) {
        return this.putFloat(f);
    }

    @Override  // com.google.common.hash.u
    public final u putFloat(float f) {
        return this.putInt(Float.floatToRawIntBits(f));
    }

    @Override  // com.google.common.hash.u
    public U putInt(int v) {
        return this.putInt(v);
    }

    @Override  // com.google.common.hash.u
    public u putInt(int v) {
        this.putByte(((byte)v));
        this.putByte(((byte)(v >>> 8)));
        this.putByte(((byte)(v >>> 16)));
        this.putByte(((byte)(v >>> 24)));
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putLong(long v) {
        return this.putLong(v);
    }

    @Override  // com.google.common.hash.u
    public u putLong(long v) {
        for(int v1 = 0; v1 < 0x40; v1 += 8) {
            this.putByte(((byte)(((int)(v >>> v1)))));
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public u putObject(Object object0, Funnel funnel0) {
        funnel0.funnel(object0, this);
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putShort(short v) {
        return this.putShort(v);
    }

    @Override  // com.google.common.hash.u
    public u putShort(short v) {
        this.putByte(((byte)v));
        this.putByte(((byte)(v >>> 8)));
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putString(CharSequence charSequence0, Charset charset0) {
        return this.putString(charSequence0, charset0);
    }

    @Override  // com.google.common.hash.u
    public u putString(CharSequence charSequence0, Charset charset0) {
        return this.putBytes(charSequence0.toString().getBytes(charset0));
    }

    @Override  // com.google.common.hash.u
    public U putUnencodedChars(CharSequence charSequence0) {
        return this.putUnencodedChars(charSequence0);
    }

    @Override  // com.google.common.hash.u
    public u putUnencodedChars(CharSequence charSequence0) {
        int v = charSequence0.length();
        for(int v1 = 0; v1 < v; ++v1) {
            this.putChar(charSequence0.charAt(v1));
        }
        return this;
    }
}

