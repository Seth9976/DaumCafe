package androidx.collection;

import kotlin.jvm.internal.A;

public abstract class r0 {
    public static final Y a;

    static {
        r0.a = new Y(0);
    }

    public static final q0 emptyObjectIntMap() {
        A.checkNotNull(r0.a, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        return r0.a;
    }

    public static final Y mutableObjectIntMapOf() {
        return new Y(0, 1, null);
    }

    public static final Y mutableObjectIntMapOf(Object object0, int v) {
        Y y0 = new Y(0, 1, null);
        y0.set(object0, v);
        return y0;
    }

    public static final Y mutableObjectIntMapOf(Object object0, int v, Object object1, int v1) {
        Y y0 = new Y(0, 1, null);
        y0.set(object0, v);
        y0.set(object1, v1);
        return y0;
    }

    public static final Y mutableObjectIntMapOf(Object object0, int v, Object object1, int v1, Object object2, int v2) {
        Y y0 = new Y(0, 1, null);
        y0.set(object0, v);
        y0.set(object1, v1);
        y0.set(object2, v2);
        return y0;
    }

    public static final Y mutableObjectIntMapOf(Object object0, int v, Object object1, int v1, Object object2, int v2, Object object3, int v3) {
        Y y0 = new Y(0, 1, null);
        y0.set(object0, v);
        y0.set(object1, v1);
        y0.set(object2, v2);
        y0.set(object3, v3);
        return y0;
    }

    public static final Y mutableObjectIntMapOf(Object object0, int v, Object object1, int v1, Object object2, int v2, Object object3, int v3, Object object4, int v4) {
        Y y0 = new Y(0, 1, null);
        y0.set(object0, v);
        y0.set(object1, v1);
        y0.set(object2, v2);
        y0.set(object3, v3);
        y0.set(object4, v4);
        return y0;
    }

    public static final q0 objectIntMap() {
        A.checkNotNull(r0.a, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.objectIntMap>");
        return r0.a;
    }

    public static final q0 objectIntMapOf(Object object0, int v) {
        q0 q00 = new Y(0, 1, null);
        ((Y)q00).set(object0, v);
        return q00;
    }

    public static final q0 objectIntMapOf(Object object0, int v, Object object1, int v1) {
        q0 q00 = new Y(0, 1, null);
        ((Y)q00).set(object0, v);
        ((Y)q00).set(object1, v1);
        return q00;
    }

    public static final q0 objectIntMapOf(Object object0, int v, Object object1, int v1, Object object2, int v2) {
        q0 q00 = new Y(0, 1, null);
        ((Y)q00).set(object0, v);
        ((Y)q00).set(object1, v1);
        ((Y)q00).set(object2, v2);
        return q00;
    }

    public static final q0 objectIntMapOf(Object object0, int v, Object object1, int v1, Object object2, int v2, Object object3, int v3) {
        q0 q00 = new Y(0, 1, null);
        ((Y)q00).set(object0, v);
        ((Y)q00).set(object1, v1);
        ((Y)q00).set(object2, v2);
        ((Y)q00).set(object3, v3);
        return q00;
    }

    public static final q0 objectIntMapOf(Object object0, int v, Object object1, int v1, Object object2, int v2, Object object3, int v3, Object object4, int v4) {
        q0 q00 = new Y(0, 1, null);
        ((Y)q00).set(object0, v);
        ((Y)q00).set(object1, v1);
        ((Y)q00).set(object2, v2);
        ((Y)q00).set(object3, v3);
        ((Y)q00).set(object4, v4);
        return q00;
    }
}

