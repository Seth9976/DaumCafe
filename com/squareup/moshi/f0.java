package com.squareup.moshi;

import java.lang.reflect.Type;

public final class f0 extends C {
    public final Type a;
    public final String b;
    public final Object c;
    public C d;

    public f0(Type type0, String s, Object object0) {
        super();
        this.a = type0;
        this.b = s;
        this.c = object0;
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        C c0 = this.d;
        if(c0 == null) {
            throw new IllegalStateException("JsonAdapter isn\'t ready");
        }
        return c0.fromJson(h0);
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        C c0 = this.d;
        if(c0 == null) {
            throw new IllegalStateException("JsonAdapter isn\'t ready");
        }
        c0.toJson(q0, object0);
    }

    @Override
    public String toString() {
        return this.d == null ? super.toString() : this.d.toString();
    }
}

