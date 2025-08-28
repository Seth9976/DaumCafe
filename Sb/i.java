package Sb;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.jvm.internal.A;
import retrofit2.g0;
import retrofit2.r;
import retrofit2.s;

public final class i extends r {
    public static final int $stable = 8;
    public final r a;

    public i(r r0) {
        A.checkNotNullParameter(r0, "mCafeGsonConverterFactory");
        super();
        this.a = r0;
    }

    @Override  // retrofit2.r
    public s requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, g0 g00) {
        A.checkNotNullParameter(type0, "type");
        A.checkNotNullParameter(arr_annotation, "parameterAnnotations");
        A.checkNotNullParameter(arr_annotation1, "methodAnnotations");
        A.checkNotNullParameter(g00, "retrofit");
        return this.a.requestBodyConverter(type0, arr_annotation, arr_annotation1, g00);
    }

    @Override  // retrofit2.r
    public s responseBodyConverter(Type type0, Annotation[] arr_annotation, g0 g00) {
        A.checkNotNullParameter(type0, "type");
        A.checkNotNullParameter(arr_annotation, "annotations");
        A.checkNotNullParameter(g00, "retrofit");
        return new h(this.a.responseBodyConverter(type0, arr_annotation, g00));
    }
}

