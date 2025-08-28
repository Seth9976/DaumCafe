package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;

public final class k implements Iterator {
    public final Iterator b;
    public Collection c;
    public final l d;

    public k(l l0) {
        super();
        this.d = l0;
        this.b = l0.e.entrySet().iterator();
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        Object object0 = this.b.next();
        this.c = (Collection)((Map.Entry)object0).getValue();
        return this.d.b(((Map.Entry)object0));
    }

    @Override
    public void remove() {
        j0.checkState(this.c != null, "no calls to next() since the last call to remove()");
        this.b.remove();
        AbstractMapBasedMultimap.access$220(this.d.f, this.c.size());
        this.c.clear();
        this.c = null;
    }
}

