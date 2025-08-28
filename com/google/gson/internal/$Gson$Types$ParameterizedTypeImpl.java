package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

final class .Gson.Types.ParameterizedTypeImpl implements Serializable, ParameterizedType {
    private final Type ownerType;
    private final Type rawType;
    private static final long serialVersionUID;
    private final Type[] typeArguments;

    public .Gson.Types.ParameterizedTypeImpl(Type type0, Type type1, Type[] arr_type) {
        boolean z = true;
        super();
        Objects.requireNonNull(type1);
        if(type1 instanceof Class) {
            if(type0 == null && (!Modifier.isStatic(((Class)type1).getModifiers()) && ((Class)type1).getEnclosingClass() != null)) {
                z = false;
            }
            a.checkArgument(z);
        }
        this.ownerType = type0 == null ? null : b.canonicalize(type0);
        this.rawType = b.canonicalize(type1);
        Type[] arr_type1 = (Type[])arr_type.clone();
        this.typeArguments = arr_type1;
        for(int v = 0; v < arr_type1.length; ++v) {
            Objects.requireNonNull(this.typeArguments[v]);
            b.a(this.typeArguments[v]);
            this.typeArguments[v] = b.canonicalize(this.typeArguments[v]);
        }
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof ParameterizedType && b.equals(this, ((ParameterizedType)object0));
    }

    @Override
    public Type[] getActualTypeArguments() {
        return (Type[])this.typeArguments.clone();
    }

    @Override
    public Type getOwnerType() {
        return this.ownerType;
    }

    @Override
    public Type getRawType() {
        return this.rawType;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode() ^ .Gson.Types.ParameterizedTypeImpl.hashCodeOrZero(this.ownerType);
    }

    private static int hashCodeOrZero(Object object0) {
        return object0 == null ? 0 : object0.hashCode();
    }

    @Override
    public String toString() {
        if(this.typeArguments.length == 0) {
            return b.typeToString(this.rawType);
        }
        StringBuilder stringBuilder0 = new StringBuilder((this.typeArguments.length + 1) * 30);
        stringBuilder0.append(b.typeToString(this.rawType));
        stringBuilder0.append("<");
        stringBuilder0.append(b.typeToString(this.typeArguments[0]));
        for(int v = 1; v < this.typeArguments.length; ++v) {
            stringBuilder0.append(", ");
            stringBuilder0.append(b.typeToString(this.typeArguments[v]));
        }
        stringBuilder0.append(">");
        return stringBuilder0.toString();
    }
}

