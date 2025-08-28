package com.google.common.base;

public final class s0 extends y0 {
    public final J i;

    public s0(A0 a00, CharSequence charSequence0, J j0) {
        this.i = j0;
        super(a00, charSequence0);
    }

    @Override  // com.google.common.base.y0
    public int separatorEnd(int v) {
        return this.i.end();
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.y0
    public int separatorStart(int v) {
        return this.i.find(v) ? this.i.start() : -1;
    }
}

