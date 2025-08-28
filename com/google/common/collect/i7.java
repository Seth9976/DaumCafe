package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Iterator;

public abstract class i7 implements Iterator {
    public final Iterator b;

    public i7(Iterator iterator0) {
        super();
        this.b = (Iterator)j0.checkNotNull(iterator0);
    }

    public abstract Object a(Object arg1);

    @Override
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public final Object next() {
        Object object0 = this.b.next();
        return this.a(object0);
    }

    @Override
    public final void remove() {
        this.b.remove();
    }
}

