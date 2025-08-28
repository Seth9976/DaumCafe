package com.google.common.collect;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Objects;

public final class y6 implements Iterator {
    public final Iterator b;
    public Map.Entry c;
    public Iterator d;

    public y6(StandardTable standardTable0) {
        super();
        this.b = standardTable0.backingMap.entrySet().iterator();
        this.d = Iterators.EmptyModifiableIterator.INSTANCE;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean hasNext() {
        return this.b.hasNext() || this.d.hasNext();
    }

    public W6 next() {
        if(!this.d.hasNext()) {
            Object object0 = this.b.next();
            this.c = (Map.Entry)object0;
            this.d = ((Map)((Map.Entry)object0).getValue()).entrySet().iterator();
        }
        Objects.requireNonNull(this.c);
        Object object1 = this.d.next();
        return g7.immutableCell(this.c.getKey(), ((Map.Entry)object1).getKey(), ((Map.Entry)object1).getValue());
    }

    @Override
    public Object next() {
        return this.next();
    }

    @Override
    public void remove() {
        this.d.remove();
        Map.Entry map$Entry0 = this.c;
        Objects.requireNonNull(map$Entry0);
        if(((Map)map$Entry0.getValue()).isEmpty()) {
            this.b.remove();
            this.c = null;
        }
    }
}

