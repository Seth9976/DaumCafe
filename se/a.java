package se;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import retrofit2.d0;
import retrofit2.g0;
import retrofit2.i;
import retrofit2.j;
import retrofit2.m0;
import tech.thdev.network.flowcalladapterfactory.internal.BodyCallAdapter;
import tech.thdev.network.flowcalladapterfactory.internal.ResponseCallAdapter;

public final class a extends i {
    public a() {
        super();
    }

    @Override  // retrofit2.i
    public j get(Type type0, Annotation[] arr_annotation, g0 g00) {
        A.checkNotNullParameter(type0, "returnType");
        A.checkNotNullParameter(arr_annotation, "annotations");
        A.checkNotNullParameter(g00, "retrofit");
        Class class0 = m0.f(type0);
        if(!A.areEqual(h.class, class0)) {
            return null;
        }
        if(!(type0 instanceof ParameterizedType)) {
            throw new IllegalStateException("Flow return type must be parameterized as Flow<Foo>");
        }
        Type type1 = m0.e(0, ((ParameterizedType)type0));
        if(A.areEqual(m0.f(type1), d0.class)) {
            if(!(type1 instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<out Foo>");
            }
            Type type2 = m0.e(0, ((ParameterizedType)type1));
            A.checkNotNullExpressionValue(type2, "getParameterUpperBound(0, responseType)");
            return new ResponseCallAdapter(type2);
        }
        A.checkNotNullExpressionValue(type1, "responseType");
        return new BodyCallAdapter(type1);
    }
}

