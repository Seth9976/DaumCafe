package com.google.common.base;

import java.util.BitSet;

public final class r extends l {
    public final char b;

    public r(char c) {
        super();
        this.b = c;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.H
    public H and(H h0) {
        return h0.matches(this.b) ? super.and(h0) : h0;
    }

    @Override  // com.google.common.base.H
    public final void d(BitSet bitSet0) {
        bitSet0.set(0, ((int)this.b));
        bitSet0.set(this.b + 1, 0x10000);
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return c != this.b;
    }

    @Override  // com.google.common.base.l
    public H negate() {
        return H.is(this.b);
    }

    @Override  // com.google.common.base.H
    public H or(H h0) {
        return h0.matches(this.b) ? H.any() : this;
    }

    @Override  // com.google.common.base.H
    public String toString() {
        return "CharMatcher.isNot(\'" + H.a(this.b) + "\')";
    }
}

