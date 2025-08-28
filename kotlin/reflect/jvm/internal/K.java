package kotlin.reflect.jvm.internal;

import kotlin.jvm.internal.A;
import o8.e;

public final class k extends m {
    public final e a;
    public final String b;

    public k(e e0) {
        A.checkNotNullParameter(e0, "signature");
        super(null);
        this.a = e0;
        this.b = e0.asString();
    }

    @Override  // kotlin.reflect.jvm.internal.m
    public String asString() {
        return this.b;
    }

    public final String getConstructorDesc() {
        return this.a.getDesc();
    }
}

