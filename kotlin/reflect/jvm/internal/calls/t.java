package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Field;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public final class t extends v {
    public t(Field field0, boolean z) {
        A.checkNotNullParameter(field0, "field");
        super(field0, z, true, null);
    }

    @Override  // kotlin.reflect.jvm.internal.calls.v
    public void checkArguments(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        super.checkArguments(arr_object);
        this.a(b0.firstOrNull(arr_object));
    }
}

