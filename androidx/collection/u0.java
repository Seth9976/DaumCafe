package androidx.collection;

import kotlin.jvm.internal.A;

public abstract class u0 {
    public static final d0 a;

    static {
        u0.a = new d0(0);
    }

    public static final t0 emptyObjectLongMap() {
        A.checkNotNull(u0.a, "null cannot be cast to non-null type androidx.collection.ObjectLongMap<K of androidx.collection.ObjectLongMapKt.emptyObjectLongMap>");
        return u0.a;
    }

    public static final d0 mutableObjectLongMapOf() {
        return new d0(0, 1, null);
    }

    public static final d0 mutableObjectLongMapOf(Object object0, long v) {
        d0 d00 = new d0(0, 1, null);
        d00.set(object0, v);
        return d00;
    }

    public static final d0 mutableObjectLongMapOf(Object object0, long v, Object object1, long v1) {
        d0 d00 = new d0(0, 1, null);
        d00.set(object0, v);
        d00.set(object1, v1);
        return d00;
    }

    public static final d0 mutableObjectLongMapOf(Object object0, long v, Object object1, long v1, Object object2, long v2) {
        d0 d00 = new d0(0, 1, null);
        d00.set(object0, v);
        d00.set(object1, v1);
        d00.set(object2, v2);
        return d00;
    }

    public static final d0 mutableObjectLongMapOf(Object object0, long v, Object object1, long v1, Object object2, long v2, Object object3, long v3) {
        d0 d00 = new d0(0, 1, null);
        d00.set(object0, v);
        d00.set(object1, v1);
        d00.set(object2, v2);
        d00.set(object3, v3);
        return d00;
    }

    public static final d0 mutableObjectLongMapOf(Object object0, long v, Object object1, long v1, Object object2, long v2, Object object3, long v3, Object object4, long v4) {
        d0 d00 = new d0(0, 1, null);
        d00.set(object0, v);
        d00.set(object1, v1);
        d00.set(object2, v2);
        d00.set(object3, v3);
        d00.set(object4, v4);
        return d00;
    }

    public static final t0 objectLongMap() {
        A.checkNotNull(u0.a, "null cannot be cast to non-null type androidx.collection.ObjectLongMap<K of androidx.collection.ObjectLongMapKt.objectLongMap>");
        return u0.a;
    }

    public static final t0 objectLongMapOf(Object object0, long v) {
        t0 t00 = new d0(0, 1, null);
        ((d0)t00).set(object0, v);
        return t00;
    }

    public static final t0 objectLongMapOf(Object object0, long v, Object object1, long v1) {
        t0 t00 = new d0(0, 1, null);
        ((d0)t00).set(object0, v);
        ((d0)t00).set(object1, v1);
        return t00;
    }

    public static final t0 objectLongMapOf(Object object0, long v, Object object1, long v1, Object object2, long v2) {
        t0 t00 = new d0(0, 1, null);
        ((d0)t00).set(object0, v);
        ((d0)t00).set(object1, v1);
        ((d0)t00).set(object2, v2);
        return t00;
    }

    public static final t0 objectLongMapOf(Object object0, long v, Object object1, long v1, Object object2, long v2, Object object3, long v3) {
        t0 t00 = new d0(0, 1, null);
        ((d0)t00).set(object0, v);
        ((d0)t00).set(object1, v1);
        ((d0)t00).set(object2, v2);
        ((d0)t00).set(object3, v3);
        return t00;
    }

    public static final t0 objectLongMapOf(Object object0, long v, Object object1, long v1, Object object2, long v2, Object object3, long v3, Object object4, long v4) {
        t0 t00 = new d0(0, 1, null);
        ((d0)t00).set(object0, v);
        ((d0)t00).set(object1, v1);
        ((d0)t00).set(object2, v2);
        ((d0)t00).set(object3, v3);
        ((d0)t00).set(object4, v4);
        return t00;
    }
}

