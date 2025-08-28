package com.google.common.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.concurrent.atomic.AtomicReference;

public final class y extends x {
    public final AtomicReference b;

    public y(AtomicReference atomicReference0) {
        this.b = atomicReference0;
        super();
    }

    @Override  // com.google.common.reflect.x
    public final void a(Class class0) {
        this.b.set(class0.getComponentType());
    }

    @Override  // com.google.common.reflect.x
    public final void b(GenericArrayType genericArrayType0) {
        Type type0 = genericArrayType0.getGenericComponentType();
        this.b.set(type0);
    }

    @Override  // com.google.common.reflect.x
    public final void d(TypeVariable typeVariable0) {
        Type type0 = F.a(typeVariable0.getBounds());
        this.b.set(type0);
    }

    @Override  // com.google.common.reflect.x
    public final void e(WildcardType wildcardType0) {
        Type type0 = F.a(wildcardType0.getUpperBounds());
        this.b.set(type0);
    }
}

