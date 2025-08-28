package androidx.compose.runtime.collection;

import U7.l;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class f {
    public static final e MutableVector(int v) {
        A.reifiedOperationMarker(0, "T?");
        return new e(new Object[v], 0);
    }

    public static final e MutableVector(int v, l l0) {
        A.reifiedOperationMarker(0, "T");
        Object[] arr_object = new Object[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_object[v1] = l0.invoke(v1);
        }
        return new e(arr_object, v);
    }

    public static e MutableVector$default(int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 16;
        }
        A.reifiedOperationMarker(0, "T?");
        return new e(new Object[v], 0);
    }

    public static final void access$checkIndex(List list0, int v) {
        int v1 = list0.size();
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("Index " + v + " is out of bounds. The list has " + v1 + " elements.");
        }
    }

    public static final void access$checkSubIndex(List list0, int v, int v1) {
        int v2 = list0.size();
        if(v > v1) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + v + ") is greater than toIndex (" + v1 + ").");
        }
        if(v < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + v + ") is less than 0.");
        }
        if(v1 > v2) {
            throw new IndexOutOfBoundsException("toIndex (" + v1 + ") is more than than the list size (" + v2 + ')');
        }
    }

    public static final e mutableVectorOf() {
        A.reifiedOperationMarker(0, "T?");
        return new e(new Object[16], 0);
    }

    public static final e mutableVectorOf(Object[] arr_object) {
        return new e(arr_object, arr_object.length);
    }
}

