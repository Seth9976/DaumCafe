package com.google.common.base;

import java.util.BitSet;

public final class p extends l {
    public final char b;

    public p(char c) {
        super();
        this.b = c;
    }

    @Override  // com.google.common.base.H
    public H and(H h0) {
        return h0.matches(this.b) ? this : H.none();
    }

    @Override  // com.google.common.base.H
    public final void d(BitSet bitSet0) {
        bitSet0.set(((int)this.b));
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return c == this.b;
    }

    @Override  // com.google.common.base.l
    public H negate() {
        return H.isNot(this.b);
    }

    @Override  // com.google.common.base.H
    public H or(H h0) {
        return h0.matches(this.b) ? h0 : super.or(h0);
    }

    @Override  // com.google.common.base.H
    public String replaceFrom(CharSequence charSequence0, char c) {
        return charSequence0.toString().replace(this.b, c);
    }

    @Override  // com.google.common.base.H
    public String toString() {
        return "CharMatcher.is(\'" + H.a(this.b) + "\')";
    }
}

