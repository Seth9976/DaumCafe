package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

public final class q extends i {
    public static final q a;

    static {
        q.a = new q();  // 初始化器: Lretrofit2/i;-><init>()V
    }

    @Override  // retrofit2.i
    public j get(Type type0, Annotation[] arr_annotation, g0 g00) {
        if(m0.f(type0) != CompletableFuture.class) {
            return null;
        }
        if(!(type0 instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type type1 = m0.e(0, ((ParameterizedType)type0));
        if(m0.f(type1) != d0.class) {
            return new m(type1);
        }
        if(!(type1 instanceof ParameterizedType)) {
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        return new p(m0.e(0, ((ParameterizedType)type1)));
    }
}

