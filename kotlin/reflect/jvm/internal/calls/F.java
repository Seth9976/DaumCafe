package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.K;

public final class f extends D implements c {
    public final Object e;

    public f(Constructor constructor0, Object object0) {
        A.checkNotNullParameter(constructor0, "constructor");
        Class class0 = constructor0.getDeclaringClass();
        A.checkNotNullExpressionValue(class0, "constructor.declaringClass");
        Type[] arr_type = constructor0.getGenericParameterTypes();
        A.checkNotNullExpressionValue(arr_type, "constructor.genericParameterTypes");
        Type[] arr_type1 = arr_type.length <= 2 ? new Type[0] : G.copyOfRange(arr_type, 1, arr_type.length - 1);
        super(constructor0, class0, null, arr_type1, null);
        this.e = object0;
    }

    @Override  // kotlin.reflect.jvm.internal.calls.D
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        K k0 = new K(3);
        k0.add(this.e);
        k0.addSpread(arr_object);
        k0.add(null);
        return ((Constructor)this.getMember()).newInstance(k0.toArray(new Object[k0.size()]));
    }
}

