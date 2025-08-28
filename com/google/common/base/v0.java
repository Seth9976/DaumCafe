package com.google.common.base;

import java.util.Iterator;

public final class v0 implements z0 {
    public final int a;

    public v0(int v) {
        super();
        this.a = v;
    }

    public y0 iterator(A0 a00, CharSequence charSequence0) {
        return new u0(this, a00, charSequence0);
    }

    @Override  // com.google.common.base.z0
    public Iterator iterator(A0 a00, CharSequence charSequence0) {
        return this.iterator(a00, charSequence0);
    }
}

