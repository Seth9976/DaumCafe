package com.google.common.hash;

import com.google.common.base.j0;
import java.io.Serializable;

final class SipHashFunction extends d implements Serializable {
    static final t SIP_HASH_24;
    private final int c;
    private final int d;
    private final long k0;
    private final long k1;
    private static final long serialVersionUID;

    static {
        SipHashFunction.SIP_HASH_24 = new SipHashFunction(2, 4, 0x706050403020100L, 0xF0E0D0C0B0A0908L);
    }

    public SipHashFunction(int v, int v1, long v2, long v3) {
        super();
        boolean z = false;
        j0.checkArgument(v > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", v);
        if(v1 > 0) {
            z = true;
        }
        j0.checkArgument(z, "The number of SipRound iterations (d=%s) during Finalization must be positive.", v1);
        this.c = v;
        this.d = v1;
        this.k0 = v2;
        this.k1 = v3;
    }

    @Override  // com.google.common.hash.d
    public int bits() {
        return 0x40;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof SipHashFunction && this.c == ((SipHashFunction)object0).c && this.d == ((SipHashFunction)object0).d && this.k0 == ((SipHashFunction)object0).k0 && this.k1 == ((SipHashFunction)object0).k1;
    }

    @Override
    public int hashCode() {
        return (int)(((long)(SipHashFunction.class.hashCode() ^ this.c ^ this.d)) ^ this.k0 ^ this.k1);
    }

    @Override  // com.google.common.hash.d
    public u newHasher() {
        return new V(this.c, this.d, this.k0, this.k1);
    }

    @Override
    public String toString() {
        return "Hashing.sipHash" + this.c + this.d + "(" + this.k0 + ", " + this.k1 + ")";
    }
}

