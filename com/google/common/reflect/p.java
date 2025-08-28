package com.google.common.reflect;

import androidx.compose.ui.contentcapture.a;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

public final class p extends b {
    public final TypeToken d;

    public p(TypeToken typeToken0, Method method0) {
        this.d = typeToken0;
        super(method0);
    }

    @Override  // com.google.common.reflect.b
    public final Type[] a() {
        o o0 = this.d.getCovariantTypeResolver();
        Type[] arr_type = this.c.getGenericExceptionTypes();
        o0.c(arr_type);
        return arr_type;
    }

    @Override  // com.google.common.reflect.b
    public final Type[] b() {
        o o0 = this.d.getInvariantTypeResolver();
        Type[] arr_type = this.c.getGenericParameterTypes();
        o0.c(arr_type);
        return arr_type;
    }

    @Override  // com.google.common.reflect.b
    public final Type c() {
        return this.d.getCovariantTypeResolver().resolveType(this.c.getGenericReturnType());
    }

    @Override  // com.google.common.reflect.c
    public TypeToken getOwnerType() {
        return this.d;
    }

    @Override  // com.google.common.reflect.c
    public String toString() {
        String s = String.valueOf(this.getOwnerType());
        String s1 = super.toString();
        return a.i(a.d(s.length() + 1, s1), s, ".", s1);
    }
}

