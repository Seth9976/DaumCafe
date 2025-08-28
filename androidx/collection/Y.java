package androidx.collection;

import kotlin.jvm.internal.A;

public abstract class y {
    public static final S a;
    public static final int[] b;

    static {
        y.a = new S(0);
        y.b = new int[0];
    }

    public static final x emptyIntSet() {
        return y.a;
    }

    public static final int[] getEmptyIntArray() {
        return y.b;
    }

    public static final int hash(int v) {
        return v * 0xCC9E2D51 ^ v * 0xCC9E2D51 << 16;
    }

    public static final x intSetOf() {
        return y.a;
    }

    public static final x intSetOf(int v) {
        return y.mutableIntSetOf(v);
    }

    public static final x intSetOf(int v, int v1) {
        return y.mutableIntSetOf(v, v1);
    }

    public static final x intSetOf(int v, int v1, int v2) {
        return y.mutableIntSetOf(v, v1, v2);
    }

    public static final x intSetOf(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "elements");
        x x0 = new S(arr_v.length);
        ((S)x0).plusAssign(arr_v);
        return x0;
    }

    public static final S mutableIntSetOf() {
        return new S(0, 1, null);
    }

    public static final S mutableIntSetOf(int v) {
        S s0 = new S(1);
        s0.plusAssign(v);
        return s0;
    }

    public static final S mutableIntSetOf(int v, int v1) {
        S s0 = new S(2);
        s0.plusAssign(v);
        s0.plusAssign(v1);
        return s0;
    }

    public static final S mutableIntSetOf(int v, int v1, int v2) {
        S s0 = new S(3);
        s0.plusAssign(v);
        s0.plusAssign(v1);
        s0.plusAssign(v2);
        return s0;
    }

    public static final S mutableIntSetOf(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "elements");
        S s0 = new S(arr_v.length);
        s0.plusAssign(arr_v);
        return s0;
    }
}

