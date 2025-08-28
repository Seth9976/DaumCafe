package com.google.common.reflect;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

public class b extends c {
    public final Method c;

    public b(Method method0) {
        super(method0);
        this.c = method0;
    }

    @Override  // com.google.common.reflect.c
    public Type[] a() {
        return this.c.getGenericExceptionTypes();
    }

    @Override  // com.google.common.reflect.c
    public Type[] b() {
        return this.c.getGenericParameterTypes();
    }

    @Override  // com.google.common.reflect.c
    public Type c() {
        return this.c.getGenericReturnType();
    }

    @Override  // com.google.common.reflect.c
    public final Annotation[][] d() {
        return this.c.getParameterAnnotations();
    }

    @Override  // com.google.common.reflect.c
    public final Object e(Object object0, Object[] arr_object) {
        return this.c.invoke(object0, arr_object);
    }

    @Override  // com.google.common.reflect.c
    public final TypeVariable[] getTypeParameters() {
        return this.c.getTypeParameters();
    }

    // 去混淆评级： 低(40)
    @Override  // com.google.common.reflect.c
    public final boolean isOverridable() {
        return !this.isFinal() && !this.isPrivate() && !this.isStatic() && !Modifier.isFinal(this.getDeclaringClass().getModifiers());
    }

    @Override  // com.google.common.reflect.c
    public final boolean isVarArgs() {
        return this.c.isVarArgs();
    }
}

