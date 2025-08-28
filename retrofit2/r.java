package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public abstract class r {
    public r() {
        super();
    }

    public static Type getParameterUpperBound(int v, ParameterizedType parameterizedType0) {
        return m0.e(v, parameterizedType0);
    }

    public static Class getRawType(Type type0) {
        return m0.f(type0);
    }

    public s requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, g0 g00) {
        return null;
    }

    public s responseBodyConverter(Type type0, Annotation[] arr_annotation, g0 g00) {
        return null;
    }

    public s stringConverter(Type type0, Annotation[] arr_annotation, g0 g00) {
        return null;
    }
}

