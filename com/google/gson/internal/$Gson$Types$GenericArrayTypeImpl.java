package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

final class .Gson.Types.GenericArrayTypeImpl implements Serializable, GenericArrayType {
    private final Type componentType;
    private static final long serialVersionUID;

    public .Gson.Types.GenericArrayTypeImpl(Type type0) {
        super();
        Objects.requireNonNull(type0);
        this.componentType = b.canonicalize(type0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof GenericArrayType && b.equals(this, ((GenericArrayType)object0));
    }

    @Override
    public Type getGenericComponentType() {
        return this.componentType;
    }

    @Override
    public int hashCode() {
        return this.componentType.hashCode();
    }

    @Override
    public String toString() {
        return b.typeToString(this.componentType) + "[]";
    }
}

