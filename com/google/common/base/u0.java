package com.google.common.base;

public final class u0 extends y0 {
    public final v0 i;

    public u0(v0 v00, A0 a00, CharSequence charSequence0) {
        this.i = v00;
        super(a00, charSequence0);
    }

    @Override  // com.google.common.base.y0
    public int separatorEnd(int v) {
        return v;
    }

    @Override  // com.google.common.base.y0
    public int separatorStart(int v) {
        int v1 = v + this.i.a;
        return v1 < this.d.length() ? v1 : -1;
    }
}

