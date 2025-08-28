package androidx.collection;

import kotlin.jvm.internal.A;

public abstract class y0 {
    public static final o0 a;

    static {
        y0.a = new o0(0);
    }

    public static final ScatterSet emptyScatterSet() {
        A.checkNotNull(y0.a, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
        return y0.a;
    }

    public static final o0 mutableScatterSetOf() {
        return new o0(0, 1, null);
    }

    public static final o0 mutableScatterSetOf(Object object0) {
        o0 o00 = new o0(1);
        o00.plusAssign(object0);
        return o00;
    }

    public static final o0 mutableScatterSetOf(Object object0, Object object1) {
        o0 o00 = new o0(2);
        o00.plusAssign(object0);
        o00.plusAssign(object1);
        return o00;
    }

    public static final o0 mutableScatterSetOf(Object object0, Object object1, Object object2) {
        o0 o00 = new o0(3);
        o00.plusAssign(object0);
        o00.plusAssign(object1);
        o00.plusAssign(object2);
        return o00;
    }

    public static final o0 mutableScatterSetOf(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        o0 o00 = new o0(arr_object.length);
        o00.plusAssign(arr_object);
        return o00;
    }

    public static final ScatterSet scatterSetOf() {
        A.checkNotNull(y0.a, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.scatterSetOf>");
        return y0.a;
    }

    public static final ScatterSet scatterSetOf(Object object0) {
        return y0.mutableScatterSetOf(object0);
    }

    public static final ScatterSet scatterSetOf(Object object0, Object object1) {
        return y0.mutableScatterSetOf(object0, object1);
    }

    public static final ScatterSet scatterSetOf(Object object0, Object object1, Object object2) {
        return y0.mutableScatterSetOf(object0, object1, object2);
    }

    public static final ScatterSet scatterSetOf(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        ScatterSet scatterSet0 = new o0(arr_object.length);
        ((o0)scatterSet0).plusAssign(arr_object);
        return scatterSet0;
    }
}

