package com.google.common.base;

import java.util.BitSet;

public final class e extends H {
    public final H b;
    public final H c;

    public e(H h0, H h1) {
        super();
        this.b = (H)j0.checkNotNull(h0);
        this.c = (H)j0.checkNotNull(h1);
    }

    @Override  // com.google.common.base.H
    @Deprecated
    public boolean apply(Object object0) {
        return super.apply(((Character)object0));
    }

    @Override  // com.google.common.base.H
    public final void d(BitSet bitSet0) {
        BitSet bitSet1 = new BitSet();
        this.b.d(bitSet1);
        BitSet bitSet2 = new BitSet();
        this.c.d(bitSet2);
        bitSet1.and(bitSet2);
        bitSet0.or(bitSet1);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return this.b.matches(c) && this.c.matches(c);
    }

    @Override  // com.google.common.base.H
    public String toString() {
        return "CharMatcher.and(" + this.b + ", " + this.c + ")";
    }
}

