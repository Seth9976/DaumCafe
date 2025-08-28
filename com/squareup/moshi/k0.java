package com.squareup.moshi;

import e7.f;
import java.lang.reflect.Type;
import java.util.Set;

public final class k0 implements B {
    @Override  // com.squareup.moshi.B
    public C create(Type type0, Set set0, h0 h00) {
        if(!set0.isEmpty()) {
            return null;
        }
        if(type0 == Boolean.TYPE) {
            return v0.a;
        }
        if(type0 == Byte.TYPE) {
            return v0.b;
        }
        if(type0 == Character.TYPE) {
            return v0.c;
        }
        if(type0 == Double.TYPE) {
            return v0.d;
        }
        if(type0 == Float.TYPE) {
            return v0.e;
        }
        if(type0 == Integer.TYPE) {
            return v0.f;
        }
        if(type0 == Long.TYPE) {
            return v0.g;
        }
        if(type0 == Short.TYPE) {
            return v0.h;
        }
        if(type0 == Boolean.class) {
            return v0.a.nullSafe();
        }
        if(type0 == Byte.class) {
            return v0.b.nullSafe();
        }
        if(type0 == Character.class) {
            return v0.c.nullSafe();
        }
        if(type0 == Double.class) {
            return v0.d.nullSafe();
        }
        if(type0 == Float.class) {
            return v0.e.nullSafe();
        }
        if(type0 == Integer.class) {
            return v0.f.nullSafe();
        }
        if(type0 == Long.class) {
            return v0.g.nullSafe();
        }
        if(type0 == Short.class) {
            return v0.h.nullSafe();
        }
        if(type0 == String.class) {
            return v0.i.nullSafe();
        }
        if(type0 == Object.class) {
            return new u0(h00).nullSafe();
        }
        Class class0 = y0.getRawType(type0);
        C c0 = f.generatedAdapter(h00, type0, class0);
        if(c0 != null) {
            return c0;
        }
        return class0.isEnum() ? new t0(class0).nullSafe() : null;
    }
}

