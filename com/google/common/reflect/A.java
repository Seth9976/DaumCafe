package com.google.common.reflect;

import com.google.common.base.z;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;

public class a extends c {
    public final Constructor c;

    public a(Constructor constructor0) {
        super(constructor0);
        this.c = constructor0;
    }

    @Override  // com.google.common.reflect.c
    public Type[] a() {
        return this.c.getGenericExceptionTypes();
    }

    @Override  // com.google.common.reflect.c
    public Type[] b() {
        int v;
        Constructor constructor0 = this.c;
        Type[] arr_type = constructor0.getGenericParameterTypes();
        if(arr_type.length > 0) {
            Class class0 = constructor0.getDeclaringClass();
            if(class0.getEnclosingConstructor() == null) {
                Method method0 = class0.getEnclosingMethod();
                if(method0 != null) {
                    v = !Modifier.isStatic(method0.getModifiers());
                }
                else if(class0.getEnclosingClass() != null && !Modifier.isStatic(class0.getModifiers())) {
                    v = 1;
                }
                else {
                    v = 0;
                }
            }
            else {
                v = 1;
            }
            if(v != 0) {
                Class[] arr_class = constructor0.getParameterTypes();
                return arr_type.length != arr_class.length || arr_class[0] != this.getDeclaringClass().getEnclosingClass() ? arr_type : ((Type[])Arrays.copyOfRange(arr_type, 1, arr_type.length));
            }
        }
        return arr_type;
    }

    @Override  // com.google.common.reflect.c
    public Type c() {
        Type type0 = this.getDeclaringClass();
        TypeVariable[] arr_typeVariable = ((Class)type0).getTypeParameters();
        return arr_typeVariable.length > 0 ? new Types.ParameterizedTypeImpl(Types.ClassOwnership.JVM_BEHAVIOR.getOwnerType(((Class)type0)), ((Class)type0), arr_typeVariable) : type0;
    }

    @Override  // com.google.common.reflect.c
    public final Annotation[][] d() {
        return this.c.getParameterAnnotations();
    }

    @Override  // com.google.common.reflect.c
    public final Object e(Object object0, Object[] arr_object) {
        Constructor constructor0;
        try {
            constructor0 = this.c;
            return constructor0.newInstance(arr_object);
        }
        catch(InstantiationException instantiationException0) {
            String s = String.valueOf(constructor0);
            throw new RuntimeException(z.k(s.length() + 8, s, " failed."), instantiationException0);
        }
    }

    @Override  // com.google.common.reflect.c
    public final TypeVariable[] getTypeParameters() {
        TypeVariable[] arr_typeVariable = this.getDeclaringClass().getTypeParameters();
        TypeVariable[] arr_typeVariable1 = this.c.getTypeParameters();
        TypeVariable[] arr_typeVariable2 = new TypeVariable[arr_typeVariable.length + arr_typeVariable1.length];
        System.arraycopy(arr_typeVariable, 0, arr_typeVariable2, 0, arr_typeVariable.length);
        System.arraycopy(arr_typeVariable1, 0, arr_typeVariable2, arr_typeVariable.length, arr_typeVariable1.length);
        return arr_typeVariable2;
    }

    @Override  // com.google.common.reflect.c
    public final boolean isOverridable() {
        return false;
    }

    @Override  // com.google.common.reflect.c
    public final boolean isVarArgs() {
        return this.c.isVarArgs();
    }
}

