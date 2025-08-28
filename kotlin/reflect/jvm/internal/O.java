package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.A;

public final class o extends r {
    public final Method a;
    public final Method b;

    public o(Method method0, Method method1) {
        A.checkNotNullParameter(method0, "getterMethod");
        super(null);
        this.a = method0;
        this.b = method1;
    }

    @Override  // kotlin.reflect.jvm.internal.r
    public String asString() {
        return V.access$getSignature(this.a);
    }

    public final Method getGetterMethod() {
        return this.a;
    }

    public final Method getSetterMethod() {
        return this.b;
    }
}

