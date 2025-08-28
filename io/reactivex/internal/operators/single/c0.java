package io.reactivex.internal.operators.single;

import java.util.Iterator;
import v7.U;
import v7.j;

public final class c0 implements Iterator {
    public final Iterator b;

    public c0(Iterator iterator0) {
        super();
        this.b = iterator0;
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public j next() {
        Object object0 = this.b.next();
        return new s0(((U)object0));
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

