package com.google.common.hash;

import java.io.Serializable;

final class Murmur3_128HashFunction extends d implements Serializable {
    static final t GOOD_FAST_HASH_128;
    static final t MURMUR3_128;
    private final int seed;
    private static final long serialVersionUID;

    static {
        Murmur3_128HashFunction.MURMUR3_128 = new Murmur3_128HashFunction(0);
        Murmur3_128HashFunction.GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(D.a);
    }

    public Murmur3_128HashFunction(int v) {
        super();
        this.seed = v;
    }

    @Override  // com.google.common.hash.d
    public int bits() {
        return 0x80;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Murmur3_128HashFunction && this.seed == ((Murmur3_128HashFunction)object0).seed;
    }

    @Override
    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.seed;
    }

    @Override  // com.google.common.hash.d
    public u newHasher() {
        u u0 = new S(16);  // 初始化器: Lcom/google/common/hash/i;-><init>(I)V
        u0.d = (long)this.seed;
        u0.e = (long)this.seed;
        u0.f = 0;
        return u0;
    }

    @Override
    public String toString() {
        return "Hashing.murmur3_128(" + this.seed + ")";
    }
}

