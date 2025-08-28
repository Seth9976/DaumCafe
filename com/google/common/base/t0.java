package com.google.common.base;

import java.util.Iterator;

public final class t0 implements z0 {
    public final K a;

    public t0(K k0) {
        super();
        this.a = k0;
    }

    public y0 iterator(A0 a00, CharSequence charSequence0) {
        return new s0(a00, charSequence0, this.a.matcher(charSequence0));
    }

    @Override  // com.google.common.base.z0
    public Iterator iterator(A0 a00, CharSequence charSequence0) {
        return this.iterator(a00, charSequence0);
    }
}

