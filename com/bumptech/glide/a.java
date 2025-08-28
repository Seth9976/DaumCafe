package com.bumptech.glide;

import U2.k;
import U2.p;

public final class a extends v {
    public a() {
        super();
    }

    // 去混淆评级： 低(20)
    @Override  // com.bumptech.glide.v
    public boolean equals(Object object0) {
        return object0 instanceof a && super.equals(object0);
    }

    @Override  // com.bumptech.glide.v
    public int hashCode() {
        return super.hashCode();
    }

    public static a with(int v) {
        return (a)new a().transition(v);
    }

    public static a with(k k0) {
        return (a)new a().transition(k0);
    }

    public static a with(p p0) {
        return (a)new a().transition(p0);
    }

    public static a withNoTransition() {
        return (a)new a().dontTransition();
    }
}

