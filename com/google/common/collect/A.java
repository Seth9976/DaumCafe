package com.google.common.collect;

import java.util.Iterator;
import java.util.Map.Entry;

public final class a implements Iterator {
    public Map.Entry b;
    public final Iterator c;
    public final AbstractBiMap d;

    public a(AbstractBiMap abstractBiMap0, Iterator iterator0) {
        super();
        this.d = abstractBiMap0;
        this.c = iterator0;
    }

    @Override
    public boolean hasNext() {
        return this.c.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        Object object0 = this.c.next();
        this.b = (Map.Entry)object0;
        return new b(this.d, ((Map.Entry)object0));
    }

    @Override
    public void remove() {
        Map.Entry map$Entry0 = this.b;
        if(map$Entry0 == null) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        Object object0 = map$Entry0.getValue();
        this.c.remove();
        this.d.removeFromInverseMap(object0);
        this.b = null;
    }
}

