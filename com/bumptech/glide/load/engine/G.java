package com.bumptech.glide.load.engine;

import D2.m;
import java.security.MessageDigest;

public final class g implements m {
    public final m a;
    public final m b;

    public g(m m0, m m1) {
        super();
        this.a = m0;
        this.b = m1;
    }

    // 去混淆评级： 低(30)
    @Override  // D2.m
    public boolean equals(Object object0) {
        return object0 instanceof g && this.a.equals(((g)object0).a) && this.b.equals(((g)object0).b);
    }

    @Override  // D2.m
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "DataCacheKey{sourceKey=" + this.a + ", signature=" + this.b + '}';
    }

    @Override  // D2.m
    public void updateDiskCacheKey(MessageDigest messageDigest0) {
        this.a.updateDiskCacheKey(messageDigest0);
        this.b.updateDiskCacheKey(messageDigest0);
    }
}

