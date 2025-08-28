package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;

public final class n implements Iterator {
    public Map.Entry b;
    public final Iterator c;
    public final o d;

    public n(o o0, Iterator iterator0) {
        super();
        this.d = o0;
        this.c = iterator0;
    }

    @Override
    public boolean hasNext() {
        return this.c.hasNext();
    }

    @Override
    public Object next() {
        Object object0 = this.c.next();
        this.b = (Map.Entry)object0;
        return ((Map.Entry)object0).getKey();
    }

    @Override
    public void remove() {
        j0.checkState(this.b != null, "no calls to next() since the last call to remove()");
        Collection collection0 = (Collection)this.b.getValue();
        this.c.remove();
        AbstractMapBasedMultimap.access$220(this.d.c, collection0.size());
        collection0.clear();
        this.b = null;
    }
}

