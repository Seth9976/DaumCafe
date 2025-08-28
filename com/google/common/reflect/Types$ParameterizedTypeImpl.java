package com.google.common.reflect;

import com.google.common.base.d0;
import com.google.common.base.j0;
import com.google.common.collect.D2;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

final class Types.ParameterizedTypeImpl implements Serializable, ParameterizedType {
    private final ImmutableList argumentsList;
    private final Type ownerType;
    private final Class rawType;
    private static final long serialVersionUID;

    public Types.ParameterizedTypeImpl(Type type0, Class class0, Type[] arr_type) {
        super();
        j0.checkNotNull(class0);
        j0.checkArgument(arr_type.length == class0.getTypeParameters().length);
        F.b(arr_type, "type parameter");
        this.ownerType = type0;
        this.rawType = class0;
        this.argumentsList = Types.JavaVersion.CURRENT.usedInGenericType(arr_type);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof ParameterizedType ? this.getRawType().equals(((ParameterizedType)object0).getRawType()) && d0.equal(this.getOwnerType(), ((ParameterizedType)object0).getOwnerType()) && Arrays.equals(this.getActualTypeArguments(), ((ParameterizedType)object0).getActualTypeArguments()) : false;
    }

    @Override
    public Type[] getActualTypeArguments() {
        return (Type[])this.argumentsList.toArray(new Type[0]);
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
        return this.ownerType == null ? this.argumentsList.hashCode() ^ this.rawType.hashCode() : this.ownerType.hashCode() ^ this.argumentsList.hashCode() ^ this.rawType.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.ownerType != null) {
            Types.JavaVersion types$JavaVersion0 = Types.JavaVersion.CURRENT;
            if(types$JavaVersion0.jdkTypeDuplicatesOwnerName()) {
                stringBuilder0.append(types$JavaVersion0.typeName(this.ownerType));
                stringBuilder0.append('.');
            }
        }
        stringBuilder0.append(this.rawType.getName());
        stringBuilder0.append('<');
        Objects.requireNonNull(Types.JavaVersion.CURRENT);
        C c0 = new C(Types.JavaVersion.CURRENT);
        Iterable iterable0 = D2.transform(this.argumentsList, c0);
        stringBuilder0.append(F.a.join(iterable0));
        stringBuilder0.append('>');
        return stringBuilder0.toString();
    }
}

