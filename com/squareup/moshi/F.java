package com.squareup.moshi;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Set;

public abstract class f {
    public final Type a;
    public final Set b;
    public final Object c;
    public final Method d;
    public final int e;
    public final C[] f;
    public final boolean g;

    public f(Type type0, Set set0, Object object0, Method method0, int v, int v1, boolean z) {
        super();
        this.a = e7.f.canonicalize(type0);
        this.b = set0;
        this.c = object0;
        this.d = method0;
        this.e = v1;
        this.f = new C[v - v1];
        this.g = z;
    }

    public final Object a(Object object0) {
        Object[] arr_object = new Object[this.f.length + 1];
        arr_object[0] = object0;
        System.arraycopy(this.f, 0, arr_object, 1, this.f.length);
        try {
            return this.d.invoke(this.c, arr_object);
        }
        catch(IllegalAccessException unused_ex) {
            throw new AssertionError();
        }
    }

    public void bind(h0 h00, B b0) {
        C[] arr_c = this.f;
        if(arr_c.length > 0) {
            Type[] arr_type = this.d.getGenericParameterTypes();
            Annotation[][] arr2_annotation = this.d.getParameterAnnotations();
            int v = this.e;
            for(int v1 = v; v1 < arr_type.length; ++v1) {
                Type type0 = ((ParameterizedType)arr_type[v1]).getActualTypeArguments()[0];
                Set set0 = e7.f.jsonAnnotations(arr2_annotation[v1]);
                arr_c[v1 - v] = !y0.equals(this.a, type0) || !this.b.equals(set0) ? h00.adapter(type0, set0) : h00.nextAdapter(b0, type0, set0);
            }
        }
    }

    public Object fromJson(h0 h00, H h0) {
        throw new AssertionError();
    }

    public void toJson(h0 h00, Q q0, Object object0) {
        throw new AssertionError();
    }
}

