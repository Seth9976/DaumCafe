package com.google.common.hash;

import java.io.Serializable;

final class HashCode.IntHashCode extends s implements Serializable {
    final int hash;
    private static final long serialVersionUID;

    public HashCode.IntHashCode(int v) {
        super();
        this.hash = v;
    }

    @Override  // com.google.common.hash.s
    public byte[] asBytes() {
        return new byte[]{((byte)this.hash), ((byte)(this.hash >> 8)), ((byte)(this.hash >> 16)), ((byte)(this.hash >> 24))};
    }

    @Override  // com.google.common.hash.s
    public int asInt() {
        return this.hash;
    }

    @Override  // com.google.common.hash.s
    public long asLong() {
        throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
    }

    @Override  // com.google.common.hash.s
    public int bits() {
        return 0x20;
    }

    @Override  // com.google.common.hash.s
    public boolean equalsSameBits(s s0) {
        int v = s0.asInt();
        return this.hash == v;
    }

    @Override  // com.google.common.hash.s
    public long padToLong() {
        return ((long)this.hash) & 0xFFFFFFFFL;
    }

    @Override  // com.google.common.hash.s
    public void writeBytesToImpl(byte[] arr_b, int v, int v1) {
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_b[v + v2] = (byte)(this.hash >> v2 * 8);
        }
    }
}

