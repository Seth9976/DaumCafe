package androidx.compose.runtime.collection;

import android.util.SparseArray;
import kotlin.jvm.internal.s;

public final class a {
    public static final int $stable = 8;
    public final SparseArray a;

    public a(int v) {
        SparseArray sparseArray0 = new SparseArray(v);
        super();
        this.a = sparseArray0;
    }

    public a(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 10;
        }
        this(v);
    }

    public final void clear() {
        this.a.clear();
    }

    public final boolean contains(int v) {
        return this.a.indexOfKey(v) >= 0;
    }

    public final Object get(int v) {
        return this.a.get(v);
    }

    public final Object get(int v, Object object0) {
        return this.a.get(v, object0);
    }

    public final int getSize() {
        return this.a.size();
    }

    public final void remove(int v) {
        this.a.remove(v);
    }

    public final void set(int v, Object object0) {
        this.a.put(v, object0);
    }
}

