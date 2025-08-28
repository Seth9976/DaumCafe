package com.google.common.hash;

import com.google.common.base.j0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

public abstract class h extends d {
    @Override  // com.google.common.hash.d
    public abstract int bits();

    @Override  // com.google.common.hash.d
    public s hashBytes(ByteBuffer byteBuffer0) {
        return this.newHasher(byteBuffer0.remaining()).putBytes(byteBuffer0).hash();
    }

    @Override  // com.google.common.hash.d
    public abstract s hashBytes(byte[] arg1, int arg2, int arg3);

    @Override  // com.google.common.hash.d
    public s hashInt(int v) {
        return this.hashBytes(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(v).array());
    }

    @Override  // com.google.common.hash.d
    public s hashLong(long v) {
        return this.hashBytes(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(v).array());
    }

    @Override  // com.google.common.hash.d
    public s hashString(CharSequence charSequence0, Charset charset0) {
        return this.hashBytes(charSequence0.toString().getBytes(charset0));
    }

    @Override  // com.google.common.hash.d
    public s hashUnencodedChars(CharSequence charSequence0) {
        int v = charSequence0.length();
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(v * 2).order(ByteOrder.LITTLE_ENDIAN);
        for(int v1 = 0; v1 < v; ++v1) {
            byteBuffer0.putChar(charSequence0.charAt(v1));
        }
        return this.hashBytes(byteBuffer0.array());
    }

    @Override  // com.google.common.hash.d
    public u newHasher() {
        return this.newHasher(0x20);
    }

    @Override  // com.google.common.hash.d
    public u newHasher(int v) {
        j0.checkArgument(v >= 0);
        return new f(this, v);
    }
}

