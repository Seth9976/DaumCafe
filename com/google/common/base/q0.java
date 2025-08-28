package com.google.common.base;

public final class q0 extends y0 {
    public final r0 i;

    public q0(r0 r00, A0 a00, CharSequence charSequence0) {
        this.i = r00;
        super(a00, charSequence0);
    }

    @Override  // com.google.common.base.y0
    public int separatorEnd(int v) {
        return this.i.a.length() + v;
    }

    @Override  // com.google.common.base.y0
    public int separatorStart(int v) {
        r0 r00 = this.i;
        int v1 = r00.a.length();
        CharSequence charSequence0 = this.d;
        int v2 = charSequence0.length();
    label_4:
        while(v <= v2 - v1) {
            int v3 = 0;
            while(v3 < v1) {
                if(charSequence0.charAt(v3 + v) == r00.a.charAt(v3)) {
                    ++v3;
                    continue;
                }
                ++v;
                continue label_4;
            }
            return v;
        }
        return -1;
    }
}

