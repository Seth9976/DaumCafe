package com.google.common.base;

import java.util.BitSet;

public final class n extends l {
    public final char b;
    public final char c;

    public n(char c, char c1) {
        super();
        j0.checkArgument(c1 >= c);
        this.b = c;
        this.c = c1;
    }

    @Override  // com.google.common.base.H
    public final void d(BitSet bitSet0) {
        bitSet0.set(((int)this.b), this.c + 1);
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return this.b <= c && c <= this.c;
    }

    @Override  // com.google.common.base.H
    public String toString() {
        return "CharMatcher.inRange(\'" + H.a(this.b) + "\', \'" + H.a(this.c) + "\')";
    }
}

