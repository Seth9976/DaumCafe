package com.google.common.collect;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

public class u implements Iterator {
    public final Iterator b;
    public final Collection c;
    public final v d;

    public u(v v0) {
        super();
        this.d = v0;
        Collection collection0 = v0.c;
        this.c = collection0;
        this.b = AbstractMapBasedMultimap.iteratorOrListIterator(collection0);
    }

    public u(v v0, Iterator iterator0) {
        super();
        this.d = v0;
        this.c = v0.c;
        this.b = iterator0;
    }

    public final void a() {
        this.d.b();
        if(this.d.c != this.c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public boolean hasNext() {
        this.a();
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        this.a();
        return this.b.next();
    }

    @Override
    public void remove() {
        this.b.remove();
        AbstractMapBasedMultimap.access$210(this.d.f);
        this.d.e();
    }
}

