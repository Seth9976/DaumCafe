package com.google.common.hash;

import com.google.common.base.I;
import com.google.common.base.j0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

public final class T extends e {
    public int a;
    public long b;
    public int c;
    public int d;
    public boolean e;

    public final void a(int v, long v1) {
        long v2 = (v1 & 0xFFFFFFFFL) << this.c | this.b;
        this.b = v2;
        int v3 = v * 8 + this.c;
        this.c = v3;
        this.d += v;
        if(v3 >= 0x20) {
            this.a = Murmur3_32HashFunction.mixH1(this.a, Murmur3_32HashFunction.mixK1(((int)v2)));
            this.b >>>= 0x20;
            this.c -= 0x20;
        }
    }

    @Override  // com.google.common.hash.e
    public s hash() {
        j0.checkState(!this.e);
        this.e = true;
        int v = this.a ^ Murmur3_32HashFunction.mixK1(((int)this.b));
        this.a = v;
        return Murmur3_32HashFunction.fmix(v, this.d);
    }

    @Override  // com.google.common.hash.e
    public U putByte(byte b) {
        return this.putByte(b);
    }

    @Override  // com.google.common.hash.e
    public u putByte(byte b) {
        this.a(1, ((long)(b & 0xFF)));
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
        ByteOrder byteOrder0 = byteBuffer0.order();
        byteBuffer0.order(ByteOrder.LITTLE_ENDIAN);
        while(byteBuffer0.remaining() >= 4) {
            this.putInt(byteBuffer0.getInt());
        }
        while(byteBuffer0.hasRemaining()) {
            this.putByte(byteBuffer0.get());
        }
        byteBuffer0.order(byteOrder0);
        return this;
    }

    @Override  // com.google.common.hash.e
    public u putBytes(byte[] arr_b, int v, int v1) {
        j0.checkPositionIndexes(v, v + v1, arr_b.length);
        int v2;
        for(v2 = 0; v2 + 4 <= v1; v2 += 4) {
            this.a(4, ((long)Murmur3_32HashFunction.getIntLittleEndian(arr_b, v2 + v)));
        }
        while(v2 < v1) {
            this.putByte(arr_b[v + v2]);
            ++v2;
        }
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putChar(char c) {
        return this.putChar(c);
    }

    @Override  // com.google.common.hash.e
    public u putChar(char c) {
        this.a(2, ((long)c));
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putInt(int v) {
        return this.putInt(v);
    }

    @Override  // com.google.common.hash.e
    public u putInt(int v) {
        this.a(4, ((long)v));
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putLong(long v) {
        return this.putLong(v);
    }

    @Override  // com.google.common.hash.e
    public u putLong(long v) {
        this.a(4, ((long)(((int)v))));
        this.a(4, v >>> 0x20);
        return this;
    }

    @Override  // com.google.common.hash.e
    public U putString(CharSequence charSequence0, Charset charset0) {
        return this.putString(charSequence0, charset0);
    }

    @Override  // com.google.common.hash.e
    public u putString(CharSequence charSequence0, Charset charset0) {
        if(I.UTF_8.equals(charset0)) {
            int v = charSequence0.length();
            int v1;
            for(v1 = 0; v1 + 4 <= v; v1 += 4) {
                int v2 = charSequence0.charAt(v1);
                int v3 = charSequence0.charAt(v1 + 1);
                int v4 = charSequence0.charAt(v1 + 2);
                int v5 = charSequence0.charAt(v1 + 3);
                if(v2 >= 0x80 || v3 >= 0x80 || v4 >= 0x80 || v5 >= 0x80) {
                    break;
                }
                this.a(4, ((long)(v3 << 8 | v2 | v4 << 16 | v5 << 24)));
            }
            while(v1 < v) {
                int v6 = charSequence0.charAt(v1);
                if(v6 < 0x80) {
                    this.a(1, ((long)v6));
                }
                else if(v6 < 0x800) {
                    this.a(2, Murmur3_32HashFunction.access$300(((char)v6)));
                }
                else if(v6 < 0xD800 || v6 > 0xDFFF) {
                    this.a(3, Murmur3_32HashFunction.charToThreeUtf8Bytes(((char)v6)));
                }
                else {
                    int v7 = Character.codePointAt(charSequence0, v1);
                    if(v7 == v6) {
                        this.putBytes(charSequence0.subSequence(v1, v).toString().getBytes(charset0));
                        return this;
                    }
                    ++v1;
                    this.a(4, Murmur3_32HashFunction.codePointToFourUtf8Bytes(v7));
                }
                ++v1;
            }
            return this;
        }
        return super.putString(charSequence0, charset0);
    }
}

