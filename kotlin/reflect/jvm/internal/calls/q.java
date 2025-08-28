package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Field;
import kotlin.L;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public final class q extends v implements c {
    public final Object f;

    public q(Field field0, boolean z, Object object0) {
        A.checkNotNullParameter(field0, "field");
        super(field0, z, false, null);
        this.f = object0;
    }

    @Override  // kotlin.reflect.jvm.internal.calls.v
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        Object object0 = b0.first(arr_object);
        ((Field)this.getMember()).set(this.f, object0);
        return L.INSTANCE;
    }
}

