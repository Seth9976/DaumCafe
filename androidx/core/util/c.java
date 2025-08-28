package androidx.core.util;

import android.util.LongSparseArray;
import kotlin.collections.B0;

public final class c extends B0 {
    public int b;
    public final LongSparseArray c;

    public c(LongSparseArray longSparseArray0) {
        this.c = longSparseArray0;
        super();
    }

    public final int getIndex() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.b < this.c.size();
    }

    @Override  // kotlin.collections.B0
    public long nextLong() {
        int v = this.b;
        this.b = v + 1;
        return this.c.keyAt(v);
    }

    public final void setIndex(int v) {
        this.b = v;
    }
}

