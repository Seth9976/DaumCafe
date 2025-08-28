package com.google.common.hash;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.zip.Checksum;

final class ChecksumHashFunction extends d implements Serializable {
    private final int bits;
    private final E checksumSupplier;
    private static final long serialVersionUID;
    private final String toString;

    public ChecksumHashFunction(E e0, int v, String s) {
        super();
        this.checksumSupplier = (E)j0.checkNotNull(e0);
        j0.checkArgument(v == 0x20 || v == 0x40, "bits (%s) must be either 32 or 64", v);
        this.bits = v;
        this.toString = (String)j0.checkNotNull(s);
    }

    @Override  // com.google.common.hash.d
    public int bits() {
        return this.bits;
    }

    @Override  // com.google.common.hash.d
    public u newHasher() {
        return new l(this, ((Checksum)this.checksumSupplier.get()));
    }

    @Override
    public String toString() {
        return this.toString;
    }
}

