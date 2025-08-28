package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

final class .Gson.Types.WildcardTypeImpl implements Serializable, WildcardType {
    private final Type lowerBound;
    private static final long serialVersionUID;
    private final Type upperBound;

    public .Gson.Types.WildcardTypeImpl(Type[] arr_type, Type[] arr_type1) {
        super();
        boolean z = true;
        a.checkArgument(arr_type1.length <= 1);
        a.checkArgument(arr_type.length == 1);
        if(arr_type1.length == 1) {
            Objects.requireNonNull(arr_type1[0]);
            b.a(arr_type1[0]);
            Class class0 = Object.class;
            if(arr_type[0] != class0) {
                z = false;
            }
            a.checkArgument(z);
            this.lowerBound = b.canonicalize(arr_type1[0]);
            this.upperBound = class0;
            return;
        }
        Objects.requireNonNull(arr_type[0]);
        b.a(arr_type[0]);
        this.lowerBound = null;
        this.upperBound = b.canonicalize(arr_type[0]);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof WildcardType && b.equals(this, ((WildcardType)object0));
    }

    @Override
    public Type[] getLowerBounds() {
        return this.lowerBound == null ? b.a : new Type[]{this.lowerBound};
    }

    @Override
    public Type[] getUpperBounds() {
        return new Type[]{this.upperBound};
    }

    @Override
    public int hashCode() {
        return this.lowerBound == null ? 1 ^ this.upperBound.hashCode() + 0x1F : this.lowerBound.hashCode() + 0x1F ^ this.upperBound.hashCode() + 0x1F;
    }

    @Override
    public String toString() {
        if(this.lowerBound != null) {
            return "? super " + b.typeToString(this.lowerBound);
        }
        return this.upperBound == Object.class ? "?" : "? extends " + b.typeToString(this.upperBound);
    }
}

