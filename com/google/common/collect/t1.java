package com.google.common.collect;

import java.util.Map.Entry;

public final class T1 extends x7 {
    public final x7 b;

    public T1(x7 x70) {
        super();
        this.b = x70;
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        Object object0 = this.b.next();
        return ((Map.Entry)object0).getKey();
    }
}

