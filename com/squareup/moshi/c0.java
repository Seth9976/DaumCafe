package com.squareup.moshi;

import e7.f;
import java.lang.reflect.Type;
import java.util.Set;

public final class c0 implements B {
    public final Type a;
    public final C b;

    public c0(Type type0, C c0) {
        super();
        this.a = type0;
        this.b = c0;
    }

    // 去混淆评级： 低(20)
    @Override  // com.squareup.moshi.B
    public C create(Type type0, Set set0, h0 h00) {
        return !set0.isEmpty() || !f.typesMatch(this.a, type0) ? null : this.b;
    }
}

