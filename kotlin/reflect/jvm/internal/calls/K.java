package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Field;
import kotlin.jvm.internal.A;

public final class k extends p implements c {
    public final Object e;

    public k(Field field0, Object object0) {
        A.checkNotNullParameter(field0, "field");
        super(field0, false, null);
        this.e = object0;
    }

    @Override  // kotlin.reflect.jvm.internal.calls.p
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        return ((Field)this.getMember()).get(this.e);
    }
}

