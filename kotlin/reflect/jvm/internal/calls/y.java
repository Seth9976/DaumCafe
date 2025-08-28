package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.K;

public final class y extends C implements c {
    public final Object f;

    public y(Method method0, Object object0) {
        A.checkNotNullParameter(method0, "method");
        Type[] arr_type = method0.getGenericParameterTypes();
        A.checkNotNullExpressionValue(arr_type, "method.genericParameterTypes");
        Type[] arr_type1 = arr_type.length <= 1 ? new Type[0] : G.copyOfRange(arr_type, 1, arr_type.length);
        super(method0, false, arr_type1, null);
        this.f = object0;
    }

    @Override  // kotlin.reflect.jvm.internal.calls.C
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        K k0 = new K(2);
        k0.add(this.f);
        k0.addSpread(arr_object);
        return this.b(null, k0.toArray(new Object[k0.size()]));
    }
}

