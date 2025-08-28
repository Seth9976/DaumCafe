package com.google.common.base;

import java.util.Iterator;

public final class r0 implements z0 {
    public final String a;

    public r0(String s) {
        super();
        this.a = s;
    }

    public y0 iterator(A0 a00, CharSequence charSequence0) {
        return new q0(this, a00, charSequence0);
    }

    @Override  // com.google.common.base.z0
    public Iterator iterator(A0 a00, CharSequence charSequence0) {
        return this.iterator(a00, charSequence0);
    }
}

