package kotlin.collections;

import V7.a;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class z0 implements a, Iterator {
    public final Iterator b;
    public int c;

    public z0(Iterator iterator0) {
        A.checkNotNullParameter(iterator0, "iterator");
        super();
        this.b = iterator0;
    }

    @Override
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public final x0 next() {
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
}

