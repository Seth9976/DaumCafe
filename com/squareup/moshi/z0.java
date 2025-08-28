package com.squareup.moshi;

import T7.a;
import e7.f;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.reflect.I;
import kotlin.reflect.d;

public abstract class z0 {
    public static final GenericArrayType asArrayType(Type type0) {
        A.checkNotNullParameter(type0, "$this$asArrayType");
        GenericArrayType genericArrayType0 = y0.arrayOf(type0);
        A.checkNotNullExpressionValue(genericArrayType0, "Types.arrayOf(this)");
        return genericArrayType0;
    }

    public static final GenericArrayType asArrayType(kotlin.reflect.A a0) {
        A.checkNotNullParameter(a0, "$this$asArrayType");
        return z0.asArrayType(I.getJavaType(a0));
    }

    public static final GenericArrayType asArrayType(d d0) {
        A.checkNotNullParameter(d0, "$this$asArrayType");
        return z0.asArrayType(a.getJavaClass(d0));
    }

    public static final Class getRawType(Type type0) {
        A.checkNotNullParameter(type0, "$this$rawType");
        Class class0 = y0.getRawType(type0);
        A.checkNotNullExpressionValue(class0, "Types.getRawType(this)");
        return class0;
    }

    public static final Set nextAnnotations(Set set0) {
        A.checkNotNullParameter(set0, "$this$nextAnnotations");
        A.reifiedOperationMarker(4, "T");
        return y0.nextAnnotations(set0, Annotation.class);
    }

    public static final WildcardType subtypeOf() {
        A.reifiedOperationMarker(6, "T");
        Type type0 = I.getJavaType(null);
        if(type0 instanceof Class) {
            type0 = f.boxIfPrimitive(((Class)type0));
            A.checkNotNullExpressionValue(type0, "Util.boxIfPrimitive(type)");
        }
        WildcardType wildcardType0 = y0.subtypeOf(type0);
        A.checkNotNullExpressionValue(wildcardType0, "Types.subtypeOf(type)");
        return wildcardType0;
    }

    public static final WildcardType supertypeOf() {
        A.reifiedOperationMarker(6, "T");
        Type type0 = I.getJavaType(null);
        if(type0 instanceof Class) {
            type0 = f.boxIfPrimitive(((Class)type0));
            A.checkNotNullExpressionValue(type0, "Util.boxIfPrimitive(type)");
        }
        WildcardType wildcardType0 = y0.supertypeOf(type0);
        A.checkNotNullExpressionValue(wildcardType0, "Types.supertypeOf(type)");
        return wildcardType0;
    }
}

