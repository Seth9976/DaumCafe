package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.A;

public final class j extends m {
    public final Method a;

    public j(Method method0) {
        A.checkNotNullParameter(method0, "method");
        super(null);
        this.a = method0;
    }

    @Override  // kotlin.reflect.jvm.internal.m
    public String asString() {
        return V.access$getSignature(this.a);
    }

    public final Method getMethod() {
        return this.a;
    }
}

