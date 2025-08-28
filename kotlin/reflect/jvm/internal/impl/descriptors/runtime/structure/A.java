package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;

public final class a {
    public final Method a;
    public final Method b;

    public a(Method method0, Method method1) {
        super();
        this.a = method0;
        this.b = method1;
    }

    public final Method getGetAccessor() {
        return this.b;
    }

    public final Method getGetType() {
        return this.a;
    }
}

