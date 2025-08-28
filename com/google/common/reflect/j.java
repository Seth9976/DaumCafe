package com.google.common.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

public final class j extends k {
    public final TypeVariable b;
    public final k c;

    public j(TypeVariable typeVariable0, k k0) {
        this.b = typeVariable0;
        this.c = k0;
        super();
    }

    @Override  // com.google.common.reflect.k
    public Type resolveInternal(TypeVariable typeVariable0, k k0) {
        return typeVariable0.getGenericDeclaration().equals(this.b.getGenericDeclaration()) ? typeVariable0 : this.c.resolveInternal(typeVariable0, k0);
    }
}

