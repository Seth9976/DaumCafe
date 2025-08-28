package com.google.common.reflect;

import com.google.common.collect.m6;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashSet;

public abstract class x {
    public final HashSet a;

    public x() {
        super();
        this.a = m6.newHashSet();
    }

    public void a(Class class0) {
    }

    public void b(GenericArrayType genericArrayType0) {
    }

    public void c(ParameterizedType parameterizedType0) {
    }

    public abstract void d(TypeVariable arg1);

    public abstract void e(WildcardType arg1);

    public final void visit(Type[] arr_type) {
        for(int v = 0; v < arr_type.length; ++v) {
            Type type0 = arr_type[v];
            if(type0 != null) {
                HashSet hashSet0 = this.a;
                if(hashSet0.add(type0)) {
                    try {
                        if(type0 instanceof TypeVariable) {
                            this.d(((TypeVariable)type0));
                        }
                        else if(type0 instanceof WildcardType) {
                            this.e(((WildcardType)type0));
                        }
                        else if(type0 instanceof ParameterizedType) {
                            this.c(((ParameterizedType)type0));
                        }
                        else if(type0 instanceof Class) {
                            this.a(((Class)type0));
                        }
                        else {
                            if(!(type0 instanceof GenericArrayType)) {
                                throw new AssertionError("Unknown type: " + type0);
                            }
                            this.b(((GenericArrayType)type0));
                        }
                        continue;
                    }
                    catch(Throwable throwable0) {
                    }
                    hashSet0.remove(type0);
                    throw throwable0;
                }
            }
        }
    }
}

