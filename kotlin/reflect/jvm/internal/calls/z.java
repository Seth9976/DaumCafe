package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Method;
import kotlin.collections.G;
import kotlin.jvm.internal.A;

public final class z extends C {
    public z(Method method0) {
        A.checkNotNullParameter(method0, "method");
        super(method0, false, null, 6, null);
    }

    @Override  // kotlin.reflect.jvm.internal.calls.C
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        Object object0 = arr_object[0];
        return arr_object.length > 1 ? this.b(object0, G.copyOfRange(arr_object, 1, arr_object.length)) : this.b(object0, new Object[0]);
    }
}

