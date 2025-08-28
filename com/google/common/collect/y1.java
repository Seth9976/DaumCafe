package com.google.common.collect;

import java.util.Map.Entry;

public final class Y1 extends x7 {
    public final x7 b;

    public Y1(ImmutableMapValues immutableMapValues0) {
        super();
        this.b = immutableMapValues0.map.entrySet().iterator();
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        Object object0 = this.b.next();
        return ((Map.Entry)object0).getValue();
    }
}

