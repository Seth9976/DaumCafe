package com.google.common.base;

public final class o0 extends y0 {
    public final p0 i;

    public o0(p0 p00, A0 a00, CharSequence charSequence0) {
        this.i = p00;
        super(a00, charSequence0);
    }

    @Override  // com.google.common.base.y0
    public final int separatorEnd(int v) {
        return v + 1;
    }

    @Override  // com.google.common.base.y0
    public final int separatorStart(int v) {
        return this.i.a.indexIn(this.d, v);
    }
}

