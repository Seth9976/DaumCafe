package qe;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.g0;
import retrofit2.r;
import retrofit2.s;

public final class a extends r {
    public final d a;

    public a(d d0) {
        super();
        this.a = d0;
    }

    public static a create() {
        return a.create(new d());
    }

    public static a create(d d0) {
        if(d0 == null) {
            throw new NullPointerException("gson == null");
        }
        return new a(d0);
    }

    @Override  // retrofit2.r
    public s requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, g0 g00) {
        u6.a a0 = u6.a.get(type0);
        TypeAdapter typeAdapter0 = this.a.getAdapter(a0);
        return new b(this.a, typeAdapter0);
    }

    @Override  // retrofit2.r
    public s responseBodyConverter(Type type0, Annotation[] arr_annotation, g0 g00) {
        u6.a a0 = u6.a.get(type0);
        TypeAdapter typeAdapter0 = this.a.getAdapter(a0);
        return new c(this.a, typeAdapter0);
    }
}

