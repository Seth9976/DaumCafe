package com.squareup.moshi;

import e7.f;
import java.lang.reflect.Type;
import java.util.Set;

public final class d0 implements B {
    public final Type a;
    public final Class b;
    public final C c;

    public d0(Type type0, Class class0, C c0) {
        super();
        this.a = type0;
        this.b = class0;
        this.c = c0;
    }

    // 去混淆评级： 低(20)
    @Override  // com.squareup.moshi.B
    public C create(Type type0, Set set0, h0 h00) {
        return !f.typesMatch(this.a, type0) || set0.size() != 1 || !f.isAnnotationPresent(set0, this.b) ? null : this.c;
    }
}

