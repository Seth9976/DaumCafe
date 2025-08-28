package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Method;
import kotlin.jvm.internal.A;

public final class x extends C implements c {
    public x(Method method0) {
        A.checkNotNullParameter(method0, "method");
        super(method0, false, null, 4, null);
    }

    @Override  // kotlin.reflect.jvm.internal.calls.C
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        return this.b(null, arr_object);
    }
}

