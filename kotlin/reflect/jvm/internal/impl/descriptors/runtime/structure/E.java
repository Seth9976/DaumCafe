package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;

public final class e {
    public final Method a;
    public final Method b;

    public e(Method method0, Method method1) {
        super();
        this.a = method0;
        this.b = method1;
    }

    public final Method getGetName() {
        return this.b;
    }

    public final Method getGetParameters() {
        return this.a;
    }
}

