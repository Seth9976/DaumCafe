package androidx.core.util;

import V7.a;
import android.util.LongSparseArray;
import java.util.Iterator;

public final class d implements a, Iterator {
    public int b;
    public final LongSparseArray c;

    public d(LongSparseArray longSparseArray0) {
        super();
        this.c = longSparseArray0;
    }

    public final int getIndex() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.b < this.c.size();
    }

    @Override
    public Object next() {
        int v = this.b;
        this.b = v + 1;
        return this.c.valueAt(v);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex(int v) {
        this.b = v;
    }
}

