package kotlin.reflect.jvm.internal.impl.utils;

import U7.l;
import kotlin.jvm.internal.Lambda;

final class FunctionsKt.ALWAYS_TRUE.1 extends Lambda implements l {
    public static final FunctionsKt.ALWAYS_TRUE.1 INSTANCE;

    static {
        FunctionsKt.ALWAYS_TRUE.1.INSTANCE = new FunctionsKt.ALWAYS_TRUE.1();
    }

    public FunctionsKt.ALWAYS_TRUE.1() {
        super(1);
    }

    public final Boolean invoke(Object object0) {
        return true;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

