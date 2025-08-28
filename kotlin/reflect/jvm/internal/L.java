package kotlin.reflect.jvm.internal;

import kotlin.jvm.internal.A;
import o8.e;

public final class l extends m {
    public final e a;
    public final String b;

    public l(e e0) {
        A.checkNotNullParameter(e0, "signature");
        super(null);
        this.a = e0;
        this.b = e0.asString();
    }

    @Override  // kotlin.reflect.jvm.internal.m
    public String asString() {
        return this.b;
    }

    public final String getMethodDesc() {
        return this.a.getDesc();
    }

    public final String getMethodName() {
        return this.a.getName();
    }
}

