package androidx.compose.runtime;

import V7.a;
import androidx.compose.runtime.tooling.b;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

public final class g0 implements a, Iterator {
    public final x1 b;
    public final int c;
    public int d;
    public final int e;

    public g0(x1 x10, int v, int v1) {
        super();
        this.b = x10;
        this.c = v1;
        this.d = v;
        this.e = x10.getVersion$runtime_release();
        if(x10.getWriter$runtime_release()) {
            throw new ConcurrentModificationException();
        }
    }

    public final int getEnd() {
        return this.c;
    }

    public final x1 getTable() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.d < this.c;
    }

    public b next() {
        x1 x10 = this.b;
        int v = this.e;
        if(x10.getVersion$runtime_release() != v) {
            throw new ConcurrentModificationException();
        }
        int v1 = this.d;
        this.d = z1.access$groupSize(x10.getGroups(), v1) + v1;
        return new y1(x10, v1, v);
    }

    @Override
    public Object next() {
        return this.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

