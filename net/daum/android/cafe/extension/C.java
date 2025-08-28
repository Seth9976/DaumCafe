package net.daum.android.cafe.extension;

import U7.a;
import android.util.SparseArray;
import kotlin.jvm.internal.A;

public abstract class c {
    public static final void compareAndSet(Object[] arr_object, int v, Object object0, Object object1) {
        A.checkNotNullParameter(arr_object, "<this>");
        if(v >= 0 && v < arr_object.length && A.areEqual(arr_object[v], object0)) {
            arr_object[v] = object1;
        }
    }

    public static final Object getOrPut(SparseArray sparseArray0, int v, a a0) {
        A.checkNotNullParameter(sparseArray0, "<this>");
        A.checkNotNullParameter(a0, "defaultValue");
        Object object0 = sparseArray0.get(v);
        if(object0 == null) {
            object0 = a0.invoke();
            sparseArray0.put(v, object0);
        }
        return object0;
    }
}

