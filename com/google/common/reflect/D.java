package com.google.common.reflect;

import com.google.common.base.j0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.m1;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;

public final class d implements AnnotatedElement {
    public final c a;
    public final int b;
    public final TypeToken c;
    public final ImmutableList d;

    public d(c c0, int v, TypeToken typeToken0, Annotation[] arr_annotation) {
        super();
        this.a = c0;
        this.b = v;
        this.c = typeToken0;
        this.d = ImmutableList.copyOf(arr_annotation);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof d && this.b == ((d)object0).b && this.a.equals(((d)object0).a);
    }

    @Override
    public Annotation getAnnotation(Class class0) {
        j0.checkNotNull(class0);
        for(Object object0: this.d) {
            Annotation annotation0 = (Annotation)object0;
            if(class0.isInstance(annotation0)) {
                return (Annotation)class0.cast(annotation0);
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    @Override
    public Annotation[] getAnnotations() {
        return this.getDeclaredAnnotations();
    }

    @Override
    public Annotation[] getAnnotationsByType(Class class0) {
        return this.getDeclaredAnnotationsByType(class0);
    }

    @Override
    public Annotation getDeclaredAnnotation(Class class0) {
        j0.checkNotNull(class0);
        return (Annotation)m1.from(this.d).filter(class0).first().orNull();
    }

    @Override
    public Annotation[] getDeclaredAnnotations() {
        return (Annotation[])this.d.toArray(new Annotation[0]);
    }

    @Override
    public Annotation[] getDeclaredAnnotationsByType(Class class0) {
        return (Annotation[])m1.from(this.d).filter(class0).toArray(class0);
    }

    public c getDeclaringInvokable() {
        return this.a;
    }

    public TypeToken getType() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.b;
    }

    @Override
    public boolean isAnnotationPresent(Class class0) {
        return this.getAnnotation(class0) != null;
    }

    @Override
    public String toString() {
        return this.c + " arg" + this.b;
    }
}

