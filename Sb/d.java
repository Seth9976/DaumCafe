package Sb;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.g0;
import retrofit2.r;
import retrofit2.s;

public final class d extends r {
    public final b a;

    public d(b b0) {
        super();
        this.a = b0;
    }

    @Override  // retrofit2.r
    public s requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, g0 g00) {
        return this.a.requestBodyConverter(type0, arr_annotation, arr_annotation1, g00);
    }

    @Override  // retrofit2.r
    public s responseBodyConverter(Type type0, Annotation[] arr_annotation, g0 g00) {
        return new c(this, arr_annotation, this.a.responseBodyConverter(type0, arr_annotation, g00));
    }
}

