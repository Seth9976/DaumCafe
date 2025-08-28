package androidx.collection;

import java.util.List;
import kotlin.jvm.internal.A;

public abstract class s0 {
    public static final Object[] a;
    public static final c0 b;

    static {
        s0.a = new Object[0];
        s0.b = new c0(0);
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

    public static final Object[] access$getEmptyArray$p() {
        return s0.a;
    }

    public static final ObjectList emptyObjectList() {
        A.checkNotNull(s0.b, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
        return s0.b;
    }

    public static final c0 mutableObjectListOf() {
        return new c0(0, 1, null);
    }

    public static final c0 mutableObjectListOf(Object object0) {
        c0 c00 = new c0(1);
        c00.add(object0);
        return c00;
    }

    public static final c0 mutableObjectListOf(Object object0, Object object1) {
        c0 c00 = new c0(2);
        c00.add(object0);
        c00.add(object1);
        return c00;
    }

    public static final c0 mutableObjectListOf(Object object0, Object object1, Object object2) {
        c0 c00 = new c0(3);
        c00.add(object0);
        c00.add(object1);
        c00.add(object2);
        return c00;
    }

    public static final c0 mutableObjectListOf(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        c0 c00 = new c0(arr_object.length);
        c00.plusAssign(arr_object);
        return c00;
    }

    public static final ObjectList objectListOf() {
        A.checkNotNull(s0.b, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.objectListOf>");
        return s0.b;
    }

    public static final ObjectList objectListOf(Object object0) {
        return s0.mutableObjectListOf(object0);
    }

    public static final ObjectList objectListOf(Object object0, Object object1) {
        return s0.mutableObjectListOf(object0, object1);
    }

    public static final ObjectList objectListOf(Object object0, Object object1, Object object2) {
        return s0.mutableObjectListOf(object0, object1, object2);
    }

    public static final ObjectList objectListOf(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        ObjectList objectList0 = new c0(arr_object.length);
        ((c0)objectList0).plusAssign(arr_object);
        return objectList0;
    }
}

