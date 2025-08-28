package com.google.common.hash;

import java.io.Serializable;

final class HashCode.LongHashCode extends s implements Serializable {
    final long hash;
    private static final long serialVersionUID;

    public HashCode.LongHashCode(long v) {
        super();
        this.hash = v;
    }

    @Override  // com.google.common.hash.s
    public byte[] asBytes() {
        return new byte[]{((byte)(((int)this.hash))), ((byte)(((int)(this.hash >> 8)))), ((byte)(((int)(this.hash >> 16)))), ((byte)(((int)(this.hash >> 24)))), ((byte)(((int)(this.hash >> 0x20)))), ((byte)(((int)(this.hash >> 40)))), ((byte)(((int)(this.hash >> 0x30)))), ((byte)(((int)(this.hash >> 56))))};
    }

    @Override  // com.google.common.hash.s
    public int asInt() {
        return (int)this.hash;
    }

    @Override  // com.google.common.hash.s
    public long asLong() {
        return this.hash;
    }

    @Override  // com.google.common.hash.s
    public int bits() {
        return 0x40;
    }

    @Override  // com.google.common.hash.s
    public boolean equalsSameBits(s s0) {
        long v = s0.asLong();
        return this.hash == v;
    }

    @Override  // com.google.common.hash.s
    public long padToLong() {
        return this.hash;
    }

    @Override  // com.google.common.hash.s
    public void writeBytesToImpl(byte[] arr_b, int v, int v1) {
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_b[v + v2] = (byte)(((int)(this.hash >> v2 * 8)));
        }
    }
}

