package kotlin.sequences;

import V7.a;
import java.util.Iterator;
import kotlin.collections.h0;
import kotlin.collections.x0;

public final class p implements a, Iterator {
    public final Iterator b;
    public int c;

    public p(q q0) {
        super();
        this.b = q.access$getSequence$p(q0).iterator();
    }

    public final int getIndex() {
        return this.c;
    }

    public final Iterator getIterator() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public x0 next() {
        int v = this.c;
        this.c = v + 1;
        if(v < 0) {
            h0.throwIndexOverflow();
        }
        Object object0 = this.b.next();
        return new x0(v, object0);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex(int v) {
        this.c = v;
    }
}

