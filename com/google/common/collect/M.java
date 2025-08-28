package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Objects;

public abstract class m implements Iterator {
    public final Iterator b;
    public Object c;
    public Collection d;
    public Iterator e;
    public final AbstractMapBasedMultimap f;

    public m(AbstractMapBasedMultimap abstractMapBasedMultimap0) {
        super();
        this.f = abstractMapBasedMultimap0;
        this.b = abstractMapBasedMultimap0.map.entrySet().iterator();
        this.c = null;
        this.d = null;
        this.e = Iterators.EmptyModifiableIterator.INSTANCE;
    }

    public abstract Object a(Object arg1, Object arg2);

    // 去混淆评级： 低(20)
    @Override
    public boolean hasNext() {
        return this.b.hasNext() || this.e.hasNext();
    }

    @Override
    public Object next() {
        if(!this.e.hasNext()) {
            Object object0 = this.b.next();
            this.c = ((Map.Entry)object0).getKey();
            Collection collection0 = (Collection)((Map.Entry)object0).getValue();
            this.d = collection0;
            this.e = collection0.iterator();
        }
        Object object1 = this.c;
        Object object2 = this.e.next();
        return this.a(object1, object2);
    }

    @Override
    public void remove() {
        this.e.remove();
        Collection collection0 = this.d;
        Objects.requireNonNull(collection0);
        if(collection0.isEmpty()) {
            this.b.remove();
        }
        AbstractMapBasedMultimap.access$210(this.f);
    }
}

