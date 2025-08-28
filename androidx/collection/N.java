package androidx.collection;

import kotlin.jvm.internal.A;

public abstract class n {
    public static final M a;

    static {
        n.a = new M(0);
    }

    public static final m emptyFloatList() {
        return n.a;
    }

    public static final m floatListOf() {
        return n.a;
    }

    public static final m floatListOf(float f) {
        return n.mutableFloatListOf(f);
    }

    public static final m floatListOf(float f, float f1) {
        return n.mutableFloatListOf(f, f1);
    }

    public static final m floatListOf(float f, float f1, float f2) {
        return n.mutableFloatListOf(f, f1, f2);
    }

    public static final m floatListOf(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "elements");
        m m0 = new M(arr_f.length);
        ((M)m0).plusAssign(arr_f);
        return m0;
    }

    public static final M mutableFloatListOf() {
        return new M(0, 1, null);
    }

    public static final M mutableFloatListOf(float f) {
        M m0 = new M(1);
        m0.add(f);
        return m0;
    }

    public static final M mutableFloatListOf(float f, float f1) {
        M m0 = new M(2);
        m0.add(f);
        m0.add(f1);
        return m0;
    }

    public static final M mutableFloatListOf(float f, float f1, float f2) {
        M m0 = new M(3);
        m0.add(f);
        m0.add(f1);
        m0.add(f2);
        return m0;
    }

    public static final M mutableFloatListOf(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "elements");
        M m0 = new M(arr_f.length);
        m0.plusAssign(arr_f);
        return m0;
    }
}

