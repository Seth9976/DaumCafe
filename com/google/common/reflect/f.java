package com.google.common.reflect;

import com.google.common.base.Z;
import com.google.common.base.j0;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.concurrent.atomic.AtomicReference;

public abstract class F {
    public static final Z a;

    static {
        F.a = Z.on(", ").useForNull("null");
    }

    public static Type a(Type[] arr_type) {
        for(int v = 0; v < arr_type.length; ++v) {
            Type type0 = F.c(arr_type[v]);
            if(type0 != null) {
                return !(type0 instanceof Class) || !((Class)type0).isPrimitive() ? new Types.WildcardTypeImpl(new Type[0], new Type[]{type0}) : ((Class)type0);
            }
        }
        return null;
    }

    public static void b(Type[] arr_type, String s) {
        for(int v = 0; v < arr_type.length; ++v) {
            Type type0 = arr_type[v];
            if(type0 instanceof Class) {
                j0.checkArgument(!((Class)type0).isPrimitive(), "Primitive type \'%s\' used as %s", ((Class)type0), s);
            }
        }
    }

    public static Type c(Type type0) {
        j0.checkNotNull(type0);
        AtomicReference atomicReference0 = new AtomicReference();
        new y(atomicReference0).visit(new Type[]{type0});
        return (Type)atomicReference0.get();
    }

    public static Type d(Type type0) {
        if(type0 instanceof WildcardType) {
            Type[] arr_type = ((WildcardType)type0).getLowerBounds();
            j0.checkArgument(arr_type.length <= 1, "Wildcard cannot have more than one lower bounds.");
            if(arr_type.length == 1) {
                return new Types.WildcardTypeImpl(new Type[]{F.d(arr_type[0])}, new Type[]{Object.class});
            }
            Type[] arr_type1 = ((WildcardType)type0).getUpperBounds();
            j0.checkArgument(arr_type1.length == 1, "Wildcard should have only one upper bound.");
            Type[] arr_type2 = {F.d(arr_type1[0])};
            return new Types.WildcardTypeImpl(new Type[0], arr_type2);
        }
        return Types.JavaVersion.CURRENT.newArrayType(type0);
    }

    public static TypeVariable e(GenericDeclaration genericDeclaration0, String s, Type[] arr_type) {
        if(arr_type.length == 0) {
            arr_type = new Type[]{Object.class};
        }
        E e0 = new E(new D(genericDeclaration0, s, arr_type));
        return (TypeVariable)e.newProxy(TypeVariable.class, e0);
    }

    public static ParameterizedType f(Type type0, Class class0, Type[] arr_type) {
        if(type0 == null) {
            return new Types.ParameterizedTypeImpl(Types.ClassOwnership.JVM_BEHAVIOR.getOwnerType(class0), class0, arr_type);
        }
        j0.checkNotNull(arr_type);
        j0.checkArgument(class0.getEnclosingClass() != null, "Owner type for unenclosed %s", class0);
        return new Types.ParameterizedTypeImpl(type0, class0, arr_type);
    }
}

