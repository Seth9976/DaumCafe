package com.google.common.reflect;

import com.google.common.base.j0;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.T4;
import com.google.common.collect.V1;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;

public final class o {
    public final k a;

    public o() {
        super();
        this.a = new k();
    }

    public o(k k0) {
        super();
        this.a = k0;
    }

    public static void a(HashMap hashMap0, Type type0, Type type1) {
        if(type0.equals(type1)) {
            return;
        }
        new h(hashMap0, type1).visit(new Type[]{type0});
    }

    public final Type[] b(Type[] arr_type) {
        Type[] arr_type1 = new Type[arr_type.length];
        for(int v = 0; v < arr_type.length; ++v) {
            arr_type1[v] = this.resolveType(arr_type[v]);
        }
        return arr_type1;
    }

    public final void c(Type[] arr_type) {
        for(int v = 0; v < arr_type.length; ++v) {
            arr_type[v] = this.resolveType(arr_type[v]);
        }
    }

    public final o d(Map map0) {
        this.a.getClass();
        V1 v10 = ImmutableMap.builder();
        v10.putAll(this.a.a);
        for(Object object0: map0.entrySet()) {
            l l0 = (l)((Map.Entry)object0).getKey();
            Type type0 = (Type)((Map.Entry)object0).getValue();
            l0.getClass();
            j0.checkArgument(!(type0 instanceof TypeVariable ? l0.a(((TypeVariable)type0)) : false), "Type variable %s bound to itself", l0);
            v10.put(l0, type0);
        }
        return new o(new k(v10.buildOrThrow()));
    }

    public Type resolveType(Type type0) {
        j0.checkNotNull(type0);
        if(type0 instanceof TypeVariable) {
            this.a.getClass();
            j j0 = new j(((TypeVariable)type0), this.a);
            return this.a.resolveInternal(((TypeVariable)type0), j0);
        }
        if(type0 instanceof ParameterizedType) {
            Type type1 = ((ParameterizedType)type0).getOwnerType();
            return type1 == null ? F.f(null, ((Class)this.resolveType(((ParameterizedType)type0).getRawType())), this.b(((ParameterizedType)type0).getActualTypeArguments())) : F.f(this.resolveType(type1), ((Class)this.resolveType(((ParameterizedType)type0).getRawType())), this.b(((ParameterizedType)type0).getActualTypeArguments()));
        }
        if(type0 instanceof GenericArrayType) {
            return F.d(this.resolveType(((GenericArrayType)type0).getGenericComponentType()));
        }
        if(type0 instanceof WildcardType) {
            Type[] arr_type = ((WildcardType)type0).getLowerBounds();
            Type[] arr_type1 = ((WildcardType)type0).getUpperBounds();
            return new Types.WildcardTypeImpl(this.b(arr_type), this.b(arr_type1));
        }
        return type0;
    }

    public o where(Type type0, Type type1) {
        HashMap hashMap0 = T4.newHashMap();
        o.a(hashMap0, ((Type)j0.checkNotNull(type0)), ((Type)j0.checkNotNull(type1)));
        return this.d(hashMap0);
    }
}

