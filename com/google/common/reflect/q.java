package com.google.common.reflect;

import com.google.common.base.Z;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;

public final class q extends a {
    public final TypeToken d;

    public q(TypeToken typeToken0, Constructor constructor0) {
        this.d = typeToken0;
        super(constructor0);
    }

    @Override  // com.google.common.reflect.a
    public final Type[] a() {
        o o0 = this.d.getCovariantTypeResolver();
        Type[] arr_type = this.c.getGenericExceptionTypes();
        o0.c(arr_type);
        return arr_type;
    }

    @Override  // com.google.common.reflect.a
    public final Type[] b() {
        o o0 = this.d.getInvariantTypeResolver();
        Type[] arr_type = super.b();
        o0.c(arr_type);
        return arr_type;
    }

    @Override  // com.google.common.reflect.a
    public final Type c() {
        return this.d.getCovariantTypeResolver().resolveType(super.c());
    }

    @Override  // com.google.common.reflect.c
    public TypeToken getOwnerType() {
        return this.d;
    }

    @Override  // com.google.common.reflect.c
    public String toString() {
        String s = String.valueOf(this.getOwnerType());
        String s1 = Z.on(", ").join(this.b());
        return androidx.compose.ui.contentcapture.a.n(s, androidx.compose.ui.contentcapture.a.d(s.length() + 2, s1), "(", s1, ")");
    }
}

