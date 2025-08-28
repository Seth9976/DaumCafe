package com.google.common.reflect;

import com.google.common.base.k0;
import com.google.common.base.m0;
import com.google.common.collect.D2;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.List;

final class Types.WildcardTypeImpl implements Serializable, WildcardType {
    private final ImmutableList lowerBounds;
    private static final long serialVersionUID;
    private final ImmutableList upperBounds;

    public Types.WildcardTypeImpl(Type[] arr_type, Type[] arr_type1) {
        super();
        F.b(arr_type, "lower bound for wildcard");
        F.b(arr_type1, "upper bound for wildcard");
        this.lowerBounds = Types.JavaVersion.CURRENT.usedInGenericType(arr_type);
        this.upperBounds = Types.JavaVersion.CURRENT.usedInGenericType(arr_type1);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 instanceof WildcardType) {
            List list0 = Arrays.asList(((WildcardType)object0).getLowerBounds());
            if(this.lowerBounds.equals(list0)) {
                List list1 = Arrays.asList(((WildcardType)object0).getUpperBounds());
                return this.upperBounds.equals(list1);
            }
        }
        return false;
    }

    @Override
    public Type[] getLowerBounds() {
        return (Type[])this.lowerBounds.toArray(new Type[0]);
    }

    @Override
    public Type[] getUpperBounds() {
        return (Type[])this.upperBounds.toArray(new Type[0]);
    }

    @Override
    public int hashCode() {
        return this.lowerBounds.hashCode() ^ this.upperBounds.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("?");
        for(Object object0: this.lowerBounds) {
            stringBuilder0.append(" super ");
            stringBuilder0.append(Types.JavaVersion.CURRENT.typeName(((Type)object0)));
        }
        k0 k00 = m0.not(m0.equalTo(Object.class));
        for(Object object1: D2.filter(this.upperBounds, k00)) {
            stringBuilder0.append(" extends ");
            stringBuilder0.append(Types.JavaVersion.CURRENT.typeName(((Type)object1)));
        }
        return stringBuilder0.toString();
    }
}

