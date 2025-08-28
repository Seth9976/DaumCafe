package com.google.common.collect;

import java.util.Iterator;

public final class c5 extends h6 {
    public final Object b;
    public final Multimaps.MapMultimap c;

    public c5(Multimaps.MapMultimap multimaps$MapMultimap0, Object object0) {
        this.c = multimaps$MapMultimap0;
        this.b = object0;
        super();
    }

    @Override
    public Iterator iterator() {
        return new b5(this);
    }

    @Override
    public int size() {
        return this.c.map.containsKey(this.b);
    }
}

