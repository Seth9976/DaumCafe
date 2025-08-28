package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Method;
import kotlin.jvm.internal.A;

public final class w extends C implements c {
    public final Object f;

    public w(Method method0, Object object0) {
        A.checkNotNullParameter(method0, "method");
        super(method0, false, null, 4, null);
        this.f = object0;
    }

    @Override  // kotlin.reflect.jvm.internal.calls.C
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        return this.b(this.f, arr_object);
    }
}

