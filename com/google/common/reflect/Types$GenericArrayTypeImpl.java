package com.google.common.reflect;

import com.google.common.base.d0;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

final class Types.GenericArrayTypeImpl implements Serializable, GenericArrayType {
    private final Type componentType;
    private static final long serialVersionUID;

    public Types.GenericArrayTypeImpl(Type type0) {
        super();
        this.componentType = Types.JavaVersion.CURRENT.usedInGenericType(type0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof GenericArrayType ? d0.equal(this.getGenericComponentType(), ((GenericArrayType)object0).getGenericComponentType()) : false;
    }

    @Override
    public Type getGenericComponentType() {
        return this.componentType;
    }

    @Override
    public int hashCode() {
        return this.componentType.hashCode();
    }

    // 去混淆评级： 低(20)
    @Override
    public String toString() {
        return this.componentType instanceof Class ? ((Class)this.componentType).getName() + "[]" : this.componentType.toString() + "[]";
    }
}

