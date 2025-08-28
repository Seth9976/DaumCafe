package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.L;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class v extends D {
    public final boolean e;

    public v(Field field0, boolean z, boolean z1, s s0) {
        Class class0 = Void.TYPE;
        A.checkNotNullExpressionValue(class0, "TYPE");
        Class class1 = z1 ? field0.getDeclaringClass() : null;
        Type type0 = field0.getGenericType();
        A.checkNotNullExpressionValue(type0, "field.genericType");
        super(field0, class0, class1, new Type[]{type0}, null);
        this.e = z;
    }

    @Override  // kotlin.reflect.jvm.internal.calls.D
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        ((Field)this.getMember()).set((this.getInstanceClass() == null ? null : b0.first(arr_object)), b0.last(arr_object));
        return L.INSTANCE;
    }

    @Override  // kotlin.reflect.jvm.internal.calls.D
    public void checkArguments(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        super.checkArguments(arr_object);
        if(this.e && b0.last(arr_object) == null) {
            throw new IllegalArgumentException("null is not allowed as a value for this property.");
        }
    }
}

