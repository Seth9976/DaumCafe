package com.google.common.hash;

import com.google.common.base.j0;
import java.io.Serializable;

final class HashCode.BytesHashCode extends s implements Serializable {
    final byte[] bytes;
    private static final long serialVersionUID;

    public HashCode.BytesHashCode(byte[] arr_b) {
        super();
        this.bytes = (byte[])j0.checkNotNull(arr_b);
    }

    @Override  // com.google.common.hash.s
    public byte[] asBytes() {
        return (byte[])this.bytes.clone();
    }

    @Override  // com.google.common.hash.s
    public int asInt() {
        j0.checkState(this.bytes.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", this.bytes.length);
        return (this.bytes[3] & 0xFF) << 24 | (this.bytes[0] & 0xFF | (this.bytes[1] & 0xFF) << 8 | (this.bytes[2] & 0xFF) << 16);
    }

    @Override  // com.google.common.hash.s
    public long asLong() {
        j0.checkState(this.bytes.length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", this.bytes.length);
        return this.padToLong();
    }

    @Override  // com.google.common.hash.s
    public int bits() {
        return this.bytes.length * 8;
    }

    @Override  // com.google.common.hash.s
    public boolean equalsSameBits(s s0) {
        byte[] arr_b = s0.getBytesInternal();
        if(this.bytes.length != arr_b.length) {
            return false;
        }
        boolean z = true;
        for(int v = 0; true; ++v) {
            byte[] arr_b1 = this.bytes;
            if(v >= arr_b1.length) {
                break;
            }
            z &= arr_b1[v] == s0.getBytesInternal()[v];
        }
        return z;
    }

    @Override  // com.google.common.hash.s
    public byte[] getBytesInternal() {
        return this.bytes;
    }

    @Override  // com.google.common.hash.s
    public long padToLong() {
        long v = (long)(this.bytes[0] & 0xFF);
        for(int v1 = 1; v1 < Math.min(this.bytes.length, 8); ++v1) {
            v |= (((long)this.bytes[v1]) & 0xFFL) << v1 * 8;
        }
        return v;
    }

    @Override  // com.google.common.hash.s
    public void writeBytesToImpl(byte[] arr_b, int v, int v1) {
        System.arraycopy(this.bytes, 0, arr_b, v, v1);
    }
}

