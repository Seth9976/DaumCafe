package com.google.common.base;

import java.util.BitSet;

public final class q extends l {
    public final char b;
    public final char c;

    public q(char c, char c1) {
        super();
        this.b = c;
        this.c = c1;
    }

    @Override  // com.google.common.base.H
    public final void d(BitSet bitSet0) {
        bitSet0.set(((int)this.b));
        bitSet0.set(((int)this.c));
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return c == this.b || c == this.c;
    }

    @Override  // com.google.common.base.H
    public String toString() {
        return "CharMatcher.anyOf(\"" + H.a(this.b) + H.a(this.c) + "\")";
    }
}

