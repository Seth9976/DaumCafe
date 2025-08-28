package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.L;
import okhttp3.B0;
import okhttp3.H0;
import re.w;

public final class g extends r {
    public boolean a;

    @Override  // retrofit2.r
    public s requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, g0 g00) {
        Class class0 = m0.f(type0);
        return B0.class.isAssignableFrom(class0) ? b.a : null;
    }

    @Override  // retrofit2.r
    public s responseBodyConverter(Type type0, Annotation[] arr_annotation, g0 g00) {
        if(type0 == H0.class) {
            return m0.i(arr_annotation, w.class) ? c.a : a.a;
        }
        if(type0 == Void.class) {
            return f.a;
        }
        return this.a && type0 == L.class ? e.a : null;
    }
}

