package kotlin.jvm.internal;

import java.util.Iterator;

public abstract class h {
    public static final Iterator iterator(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        return new g(arr_object);
    }
}

