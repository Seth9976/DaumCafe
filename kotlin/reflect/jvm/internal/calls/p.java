package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class p extends D {
    public p(Field field0, boolean z, s s0) {
        Type type0 = field0.getGenericType();
        A.checkNotNullExpressionValue(type0, "field.genericType");
        super(field0, type0, (z ? field0.getDeclaringClass() : null), new Type[0], null);
    }

    @Override  // kotlin.reflect.jvm.internal.calls.D
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        Field field0 = (Field)this.getMember();
        return this.getInstanceClass() == null ? field0.get(null) : field0.get(b0.first(arr_object));
    }
}

