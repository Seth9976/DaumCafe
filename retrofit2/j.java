package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;

public final class J extends r {
    public static final J a;

    static {
        J.a = new J();  // 初始化器: Lretrofit2/r;-><init>()V
    }

    @Override  // retrofit2.r
    public s responseBodyConverter(Type type0, Annotation[] arr_annotation, g0 g00) {
        return r.getRawType(type0) != Optional.class ? null : new I(g00.responseBodyConverter(r.getParameterUpperBound(0, ((ParameterizedType)type0)), arr_annotation));
    }
}

