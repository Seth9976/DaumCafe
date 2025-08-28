package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Field;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public final class n extends p {
    public n(Field field0) {
        A.checkNotNullParameter(field0, "field");
        super(field0, true, null);
    }

    @Override  // kotlin.reflect.jvm.internal.calls.D
    public void checkArguments(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        super.checkArguments(arr_object);
        this.a(b0.firstOrNull(arr_object));
    }
}

