package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Field;
import kotlin.L;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public final class r extends v implements c {
    public r(Field field0, boolean z) {
        A.checkNotNullParameter(field0, "field");
        super(field0, z, false, null);
    }

    @Override  // kotlin.reflect.jvm.internal.calls.v
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        ((Field)this.getMember()).set(null, b0.last(arr_object));
        return L.INSTANCE;
    }
}

