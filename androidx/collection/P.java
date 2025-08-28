package androidx.collection;

import kotlin.jvm.internal.A;

public abstract class p {
    public static final N a;
    public static final float[] b;

    static {
        p.a = new N(0);
        p.b = new float[0];
    }

    public static final o emptyFloatSet() {
        return p.a;
    }

    public static final o floatSetOf() {
        return p.a;
    }

    public static final o floatSetOf(float f) {
        return p.mutableFloatSetOf(f);
    }

    public static final o floatSetOf(float f, float f1) {
        return p.mutableFloatSetOf(f, f1);
    }

    public static final o floatSetOf(float f, float f1, float f2) {
        return p.mutableFloatSetOf(f, f1, f2);
    }

    public static final o floatSetOf(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "elements");
        o o0 = new N(arr_f.length);
        ((N)o0).plusAssign(arr_f);
        return o0;
    }

    public static final float[] getEmptyFloatArray() {
        return p.b;
    }

    public static final int hash(float f) {
        int v = Float.hashCode(f);
        return v * 0xCC9E2D51 ^ v * 0xCC9E2D51 << 16;
    }

    public static final N mutableFloatSetOf() {
        return new N(0, 1, null);
    }

    public static final N mutableFloatSetOf(float f) {
        N n0 = new N(1);
        n0.plusAssign(f);
        return n0;
    }

    public static final N mutableFloatSetOf(float f, float f1) {
        N n0 = new N(2);
        n0.plusAssign(f);
        n0.plusAssign(f1);
        return n0;
    }

    public static final N mutableFloatSetOf(float f, float f1, float f2) {
        N n0 = new N(3);
        n0.plusAssign(f);
        n0.plusAssign(f1);
        n0.plusAssign(f2);
        return n0;
    }

    public static final N mutableFloatSetOf(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "elements");
        N n0 = new N(arr_f.length);
        n0.plusAssign(arr_f);
        return n0;
    }
}

