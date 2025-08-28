package com.google.common.reflect;

import com.google.common.base.Z;
import com.google.common.base.j0;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.concurrent.atomic.AtomicInteger;

public class n {
    public final AtomicInteger a;
    public static final n b;

    static {
        n.b = new n(new AtomicInteger());
    }

    public n(AtomicInteger atomicInteger0) {
        super();
        this.a = atomicInteger0;
    }

    public final Type a(Type type0) {
        j0.checkNotNull(type0);
        if(type0 instanceof Class) {
            return type0;
        }
        if(type0 instanceof TypeVariable) {
            return type0;
        }
        AtomicInteger atomicInteger0 = this.a;
        if(type0 instanceof GenericArrayType) {
            return F.d(new n(atomicInteger0).a(((GenericArrayType)type0).getGenericComponentType()));
        }
        if(type0 instanceof ParameterizedType) {
            Class class0 = (Class)((ParameterizedType)type0).getRawType();
            TypeVariable[] arr_typeVariable = class0.getTypeParameters();
            Type[] arr_type = ((ParameterizedType)type0).getActualTypeArguments();
            for(int v = 0; v < arr_type.length; ++v) {
                arr_type[v] = new m(atomicInteger0, arr_typeVariable[v]).a(arr_type[v]);
            }
            n n0 = new n(atomicInteger0);
            Type type1 = ((ParameterizedType)type0).getOwnerType();
            return type1 == null ? F.f(null, class0, arr_type) : F.f(n0.a(type1), class0, arr_type);
        }
        if(!(type0 instanceof WildcardType)) {
            throw new AssertionError("must have been one of the known types");
        }
        return ((WildcardType)type0).getLowerBounds().length == 0 ? this.b(((WildcardType)type0).getUpperBounds()) : type0;
    }

    public TypeVariable b(Type[] arr_type) {
        int v = this.a.incrementAndGet();
        String s = Z.on('&').join(arr_type);
        return F.e(n.class, "capture#" + v + "-of ? extends " + s, arr_type);
    }
}

