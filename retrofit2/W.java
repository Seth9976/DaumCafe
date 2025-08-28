package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

public final class w extends i {
    public final Executor a;

    public w(Executor executor0) {
        super();
        this.a = executor0;
    }

    @Override  // retrofit2.i
    public j get(Type type0, Annotation[] arr_annotation, g0 g00) {
        Executor executor0 = null;
        if(m0.f(type0) != h.class) {
            return null;
        }
        if(!(type0 instanceof ParameterizedType)) {
            throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        }
        Type type1 = m0.e(0, ((ParameterizedType)type0));
        if(!m0.i(arr_annotation, h0.class)) {
            executor0 = this.a;
        }
        return new t(type1, executor0);
    }
}

