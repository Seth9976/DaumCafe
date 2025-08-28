package androidx.collection;

import kotlin.jvm.internal.A;

public abstract class w {
    public static final Q a;

    static {
        w.a = new Q(0);
    }

    public static final v emptyIntObjectMap() {
        A.checkNotNull(w.a, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
        return w.a;
    }

    public static final v intObjectMapOf() {
        A.checkNotNull(w.a, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        return w.a;
    }

    public static final v intObjectMapOf(int v, Object object0) {
        v v1 = new Q(0, 1, null);
        ((Q)v1).set(v, object0);
        return v1;
    }

    public static final v intObjectMapOf(int v, Object object0, int v1, Object object1) {
        v v2 = new Q(0, 1, null);
        ((Q)v2).set(v, object0);
        ((Q)v2).set(v1, object1);
        return v2;
    }

    public static final v intObjectMapOf(int v, Object object0, int v1, Object object1, int v2, Object object2) {
        v v3 = new Q(0, 1, null);
        ((Q)v3).set(v, object0);
        ((Q)v3).set(v1, object1);
        ((Q)v3).set(v2, object2);
        return v3;
    }

    public static final v intObjectMapOf(int v, Object object0, int v1, Object object1, int v2, Object object2, int v3, Object object3) {
        v v4 = new Q(0, 1, null);
        ((Q)v4).set(v, object0);
        ((Q)v4).set(v1, object1);
        ((Q)v4).set(v2, object2);
        ((Q)v4).set(v3, object3);
        return v4;
    }

    public static final v intObjectMapOf(int v, Object object0, int v1, Object object1, int v2, Object object2, int v3, Object object3, int v4, Object object4) {
        v v5 = new Q(0, 1, null);
        ((Q)v5).set(v, object0);
        ((Q)v5).set(v1, object1);
        ((Q)v5).set(v2, object2);
        ((Q)v5).set(v3, object3);
        ((Q)v5).set(v4, object4);
        return v5;
    }

    public static final Q mutableIntObjectMapOf() {
        return new Q(0, 1, null);
    }

    public static final Q mutableIntObjectMapOf(int v, Object object0) {
        Q q0 = new Q(0, 1, null);
        q0.set(v, object0);
        return q0;
    }

    public static final Q mutableIntObjectMapOf(int v, Object object0, int v1, Object object1) {
        Q q0 = new Q(0, 1, null);
        q0.set(v, object0);
        q0.set(v1, object1);
        return q0;
    }

    public static final Q mutableIntObjectMapOf(int v, Object object0, int v1, Object object1, int v2, Object object2) {
        Q q0 = new Q(0, 1, null);
        q0.set(v, object0);
        q0.set(v1, object1);
        q0.set(v2, object2);
        return q0;
    }

    public static final Q mutableIntObjectMapOf(int v, Object object0, int v1, Object object1, int v2, Object object2, int v3, Object object3) {
        Q q0 = new Q(0, 1, null);
        q0.set(v, object0);
        q0.set(v1, object1);
        q0.set(v2, object2);
        q0.set(v3, object3);
        return q0;
    }

    public static final Q mutableIntObjectMapOf(int v, Object object0, int v1, Object object1, int v2, Object object2, int v3, Object object3, int v4, Object object4) {
        Q q0 = new Q(0, 1, null);
        q0.set(v, object0);
        q0.set(v1, object1);
        q0.set(v2, object2);
        q0.set(v3, object3);
        q0.set(v4, object4);
        return q0;
    }
}

