package com.google.common.base;

public abstract class y0 extends b {
    public final CharSequence d;
    public final H e;
    public final boolean f;
    public int g;
    public int h;

    public y0(A0 a00, CharSequence charSequence0) {
        super();
        this.g = 0;
        this.e = a00.a;
        this.f = a00.b;
        this.h = a00.d;
        this.d = charSequence0;
    }

    @Override  // com.google.common.base.b
    public final Object a() {
        int v = this.g;
        int v1;
        while((v1 = this.g) != -1) {
            int v2 = this.separatorStart(v1);
            CharSequence charSequence0 = this.d;
            if(v2 == -1) {
                v2 = charSequence0.length();
                this.g = -1;
            }
            else {
                this.g = this.separatorEnd(v2);
            }
            int v3 = this.g;
            if(v3 == v) {
                this.g = v3 + 1;
                if(v3 + 1 <= charSequence0.length()) {
                    continue;
                }
                this.g = -1;
                continue;
            }
            while(true) {
                H h0 = this.e;
                if(v >= v2 || !h0.matches(charSequence0.charAt(v))) {
                    break;
                }
                ++v;
            }
            while(v2 > v && h0.matches(charSequence0.charAt(v2 - 1))) {
                --v2;
            }
            if(this.f && v == v2) {
                v = this.g;
                continue;
            }
            int v4 = this.h;
            if(v4 == 1) {
                v2 = charSequence0.length();
                this.g = -1;
                while(v2 > v && h0.matches(charSequence0.charAt(v2 - 1))) {
                    --v2;
                }
                return charSequence0.subSequence(v, v2).toString();
            }
            this.h = v4 - 1;
            return charSequence0.subSequence(v, v2).toString();
        }
        this.b = AbstractIterator.State.DONE;
        return null;
    }

    public abstract int separatorEnd(int arg1);

    public abstract int separatorStart(int arg1);
}

