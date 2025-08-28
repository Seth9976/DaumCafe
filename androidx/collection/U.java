package androidx.collection;

import kotlin.jvm.internal.A;

public abstract class u {
    public static final P a;

    static {
        u.a = new P(0);
    }

    public static final t emptyIntList() {
        return u.a;
    }

    public static final t intListOf() {
        return u.a;
    }

    public static final t intListOf(int v) {
        return u.mutableIntListOf(v);
    }

    public static final t intListOf(int v, int v1) {
        return u.mutableIntListOf(v, v1);
    }

    public static final t intListOf(int v, int v1, int v2) {
        return u.mutableIntListOf(v, v1, v2);
    }

    public static final t intListOf(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "elements");
        t t0 = new P(arr_v.length);
        ((P)t0).plusAssign(arr_v);
        return t0;
    }

    public static final P mutableIntListOf() {
        return new P(0, 1, null);
    }

    public static final P mutableIntListOf(int v) {
        P p0 = new P(1);
        p0.add(v);
        return p0;
    }

    public static final P mutableIntListOf(int v, int v1) {
        P p0 = new P(2);
        p0.add(v);
        p0.add(v1);
        return p0;
    }

    public static final P mutableIntListOf(int v, int v1, int v2) {
        P p0 = new P(3);
        p0.add(v);
        p0.add(v1);
        p0.add(v2);
        return p0;
    }

    public static final P mutableIntListOf(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "elements");
        P p0 = new P(arr_v.length);
        p0.plusAssign(arr_v);
        return p0;
    }
}

