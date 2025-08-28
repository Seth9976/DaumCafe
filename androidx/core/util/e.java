package androidx.core.util;

import U7.a;
import U7.p;
import android.util.LongSparseArray;
import java.util.Iterator;
import kotlin.collections.B0;
import kotlin.jvm.internal.A;

public abstract class e {
    public static final boolean contains(LongSparseArray longSparseArray0, long v) {
        return longSparseArray0.indexOfKey(v) >= 0;
    }

    public static final boolean containsKey(LongSparseArray longSparseArray0, long v) {
        return longSparseArray0.indexOfKey(v) >= 0;
    }

    public static final boolean containsValue(LongSparseArray longSparseArray0, Object object0) {
        return longSparseArray0.indexOfValue(object0) >= 0;
    }

    public static final void forEach(LongSparseArray longSparseArray0, p p0) {
        int v = longSparseArray0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            p0.invoke(longSparseArray0.keyAt(v1), longSparseArray0.valueAt(v1));
        }
    }

    public static final Object getOrDefault(LongSparseArray longSparseArray0, long v, Object object0) {
        Object object1 = longSparseArray0.get(v);
        return object1 == null ? object0 : object1;
    }

    public static final Object getOrElse(LongSparseArray longSparseArray0, long v, a a0) {
        Object object0 = longSparseArray0.get(v);
        return object0 == null ? a0.invoke() : object0;
    }

    public static final int getSize(LongSparseArray longSparseArray0) {
        return longSparseArray0.size();
    }

    public static final boolean isEmpty(LongSparseArray longSparseArray0) {
        return longSparseArray0.size() == 0;
    }

    public static final boolean isNotEmpty(LongSparseArray longSparseArray0) {
        return longSparseArray0.size() != 0;
    }

    public static final B0 keyIterator(LongSparseArray longSparseArray0) {
        return new c(longSparseArray0);
    }

    public static final LongSparseArray plus(LongSparseArray longSparseArray0, LongSparseArray longSparseArray1) {
        LongSparseArray longSparseArray2 = new LongSparseArray(longSparseArray1.size() + longSparseArray0.size());
        e.putAll(longSparseArray2, longSparseArray0);
        e.putAll(longSparseArray2, longSparseArray1);
        return longSparseArray2;
    }

    public static final void putAll(LongSparseArray longSparseArray0, LongSparseArray longSparseArray1) {
        int v = longSparseArray1.size();
        for(int v1 = 0; v1 < v; ++v1) {
            longSparseArray0.put(longSparseArray1.keyAt(v1), longSparseArray1.valueAt(v1));
        }
    }

    public static final boolean remove(LongSparseArray longSparseArray0, long v, Object object0) {
        int v1 = longSparseArray0.indexOfKey(v);
        if(v1 >= 0 && A.areEqual(object0, longSparseArray0.valueAt(v1))) {
            longSparseArray0.removeAt(v1);
            return true;
        }
        return false;
    }

    public static final void set(LongSparseArray longSparseArray0, long v, Object object0) {
        longSparseArray0.put(v, object0);
    }

    public static final Iterator valueIterator(LongSparseArray longSparseArray0) {
        return new d(longSparseArray0);
    }
}

