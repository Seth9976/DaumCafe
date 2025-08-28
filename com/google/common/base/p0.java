package com.google.common.base;

import java.util.Iterator;

public final class p0 implements z0 {
    public final H a;

    public p0(H h0) {
        super();
        this.a = h0;
    }

    public y0 iterator(A0 a00, CharSequence charSequence0) {
        return new o0(this, a00, charSequence0);
    }

    @Override  // com.google.common.base.z0
    public Iterator iterator(A0 a00, CharSequence charSequence0) {
        return this.iterator(a00, charSequence0);
    }
}

