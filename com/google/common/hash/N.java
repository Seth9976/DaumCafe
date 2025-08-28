package com.google.common.hash;

public final class n extends d {
    public static final n b;

    static {
        n.b = new n();  // 初始化器: Lcom/google/common/hash/d;-><init>()V
    }

    @Override  // com.google.common.hash.d
    public int bits() {
        return 0x20;
    }

    @Override  // com.google.common.hash.d
    public u newHasher() {
        u u0 = new m(16);  // 初始化器: Lcom/google/common/hash/i;-><init>(I)V
        u0.d = false;
        u0.e = -287056435;
        u0.f = 0;
        u0.g = 0;
        u0.h = 0;
        return u0;
    }

    @Override
    public String toString() {
        return "Hashing.crc32c()";
    }
}

