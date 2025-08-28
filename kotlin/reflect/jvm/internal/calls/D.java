package kotlin.reflect.jvm.internal.calls;

import kotlin.jvm.internal.A;

public abstract class d {
    public static void checkArguments(e e0, Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        if(E.getArity(e0) == arr_object.length) {
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder("Callable expects ");
        stringBuilder0.append(E.getArity(e0));
        stringBuilder0.append(" arguments, but ");
        throw new IllegalArgumentException(B.e.l(arr_object.length, " were provided.", stringBuilder0));
    }
}

