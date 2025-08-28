package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;

public final class c {
    public final Method a;
    public final Method b;
    public final Method c;
    public final Method d;

    public c(Method method0, Method method1, Method method2, Method method3) {
        super();
        this.a = method0;
        this.b = method1;
        this.c = method2;
        this.d = method3;
    }

    public final Method getGetPermittedSubclasses() {
        return this.b;
    }

    public final Method getGetRecordComponents() {
        return this.d;
    }

    public final Method isRecord() {
        return this.c;
    }

    public final Method isSealed() {
        return this.a;
    }
}

