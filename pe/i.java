package pe;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.d0;
import retrofit2.g0;
import retrofit2.j;
import retrofit2.m0;
import v7.A;
import v7.M;
import v7.N;
import v7.a;
import v7.q;

public final class i extends retrofit2.i {
    public final M a;
    public final boolean b;

    public i(M m0, boolean z) {
        super();
        this.a = m0;
        this.b = z;
    }

    public static i create() {
        return new i(null, false);
    }

    public static i createAsync() {
        return new i(null, true);
    }

    public static i createWithScheduler(M m0) {
        if(m0 == null) {
            throw new NullPointerException("scheduler == null");
        }
        return new i(m0, false);
    }

    @Override  // retrofit2.i
    public j get(Type type0, Annotation[] arr_annotation, g0 g00) {
        String s;
        Class class0 = m0.f(type0);
        if(class0 == a.class) {
            return new h(Void.class, this.a, this.b, false, true, false, false, false, true);
        }
        boolean z = class0 == v7.j.class;
        boolean z1 = class0 == N.class;
        boolean z2 = class0 == q.class;
        if(class0 != A.class && !z && !z1 && !z2) {
            return null;
        }
        if(!(type0 instanceof ParameterizedType)) {
            if(z) {
                s = "Flowable";
            }
            else if(z1) {
                s = "Single";
            }
            else if(z2) {
                s = "Maybe";
            }
            else {
                s = "Observable";
            }
            throw new IllegalStateException(s + " return type must be parameterized as " + s + "<Foo> or " + s + "<? extends Foo>");
        }
        Type type1 = m0.e(0, ((ParameterizedType)type0));
        Class class1 = m0.f(type1);
        if(class1 == d0.class) {
            if(!(type1 instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            return new h(m0.e(0, ((ParameterizedType)type1)), this.a, this.b, false, false, z, z1, z2, false);
        }
        if(class1 == f.class) {
            if(!(type1 instanceof ParameterizedType)) {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
            return new h(m0.e(0, ((ParameterizedType)type1)), this.a, this.b, true, false, z, z1, z2, false);
        }
        return new h(type1, this.a, this.b, false, true, z, z1, z2, false);
    }
}

