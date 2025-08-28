package kotlin.sequences;

import U7.p;
import V7.a;
import java.util.Iterator;
import kotlin.collections.h0;

public final class T implements a, Iterator {
    public final Iterator b;
    public int c;
    public final U d;

    public T(U u0) {
        super();
        this.d = u0;
        this.b = U.access$getSequence$p(u0).iterator();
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
        p p0 = U.access$getTransformer$p(this.d);
        int v = this.c;
        this.c = v + 1;
        if(v < 0) {
            h0.throwIndexOverflow();
        }
        Object object0 = this.b.next();
        return p0.invoke(v, object0);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex(int v) {
        this.c = v;
    }
}

