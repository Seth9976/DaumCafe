package com.google.common.reflect;

import com.google.common.base.j0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.R1;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

public abstract class c implements AnnotatedElement, Member {
    public final Executable a;
    public final Member b;

    public c(Executable executable0) {
        super();
        j0.checkNotNull(executable0);
        this.a = executable0;
        this.b = executable0;
    }

    public abstract Type[] a();

    public abstract Type[] b();

    public abstract Type c();

    public abstract Annotation[][] d();

    public abstract Object e(Object arg1, Object[] arg2);

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof c && this.getOwnerType().equals(((c)object0).getOwnerType()) && this.b.equals(((c)object0).b);
    }

    public static c from(Constructor constructor0) {
        return new a(constructor0);
    }

    public static c from(Method method0) {
        return new b(method0);
    }

    @Override
    public final Annotation getAnnotation(Class class0) {
        return this.a.getAnnotation(class0);
    }

    @Override
    public final Annotation[] getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override
    public final Annotation[] getDeclaredAnnotations() {
        return this.a.getDeclaredAnnotations();
    }

    @Override
    public final Class getDeclaringClass() {
        return this.b.getDeclaringClass();
    }

    public final ImmutableList getExceptionTypes() {
        R1 r10 = ImmutableList.builder();
        Type[] arr_type = this.a();
        for(int v = 0; v < arr_type.length; ++v) {
            r10.add(TypeToken.of(arr_type[v]));
        }
        return r10.build();
    }

    @Override
    public final int getModifiers() {
        return this.b.getModifiers();
    }

    @Override
    public final String getName() {
        return this.b.getName();
    }

    public TypeToken getOwnerType() {
        return TypeToken.of(this.getDeclaringClass());
    }

    public final ImmutableList getParameters() {
        Type[] arr_type = this.b();
        Annotation[][] arr2_annotation = this.d();
        R1 r10 = ImmutableList.builder();
        for(int v = 0; v < arr_type.length; ++v) {
            r10.add(new d(this, v, TypeToken.of(arr_type[v]), arr2_annotation[v]));
        }
        return r10.build();
    }

    public final TypeToken getReturnType() {
        return TypeToken.of(this.c());
    }

    public abstract TypeVariable[] getTypeParameters();

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    public final Object invoke(Object object0, Object[] arr_object) {
        return this.e(object0, ((Object[])j0.checkNotNull(arr_object)));
    }

    public final boolean isAbstract() {
        return Modifier.isAbstract(this.getModifiers());
    }

    public final boolean isAccessible() {
        return this.a.isAccessible();
    }

    @Override
    public final boolean isAnnotationPresent(Class class0) {
        return this.a.isAnnotationPresent(class0);
    }

    public final boolean isFinal() {
        return Modifier.isFinal(this.getModifiers());
    }

    public final boolean isNative() {
        return Modifier.isNative(this.getModifiers());
    }

    public abstract boolean isOverridable();

    // 去混淆评级： 低(30)
    public final boolean isPackagePrivate() {
        return !this.isPrivate() && !this.isPublic() && !this.isProtected();
    }

    public final boolean isPrivate() {
        return Modifier.isPrivate(this.getModifiers());
    }

    public final boolean isProtected() {
        return Modifier.isProtected(this.getModifiers());
    }

    public final boolean isPublic() {
        return Modifier.isPublic(this.getModifiers());
    }

    public final boolean isStatic() {
        return Modifier.isStatic(this.getModifiers());
    }

    public final boolean isSynchronized() {
        return Modifier.isSynchronized(this.getModifiers());
    }

    @Override
    public final boolean isSynthetic() {
        return this.b.isSynthetic();
    }

    public abstract boolean isVarArgs();

    public final c returning(TypeToken typeToken0) {
        if(typeToken0.isSupertypeOf(this.getReturnType())) {
            return this;
        }
        String s = String.valueOf(this.getReturnType());
        String s1 = String.valueOf(typeToken0);
        throw new IllegalArgumentException(androidx.compose.ui.contentcapture.a.n("Invokable is known to return ", s1.length() + (s.length() + 35), s, ", not ", s1));
    }

    public final c returning(Class class0) {
        return this.returning(TypeToken.of(class0));
    }

    public final void setAccessible(boolean z) {
        this.a.setAccessible(z);
    }

    @Override
    public String toString() {
        return this.b.toString();
    }

    public final boolean trySetAccessible() {
        try {
            this.a.setAccessible(true);
            return true;
        }
        catch(RuntimeException unused_ex) {
            return false;
        }
    }
}

