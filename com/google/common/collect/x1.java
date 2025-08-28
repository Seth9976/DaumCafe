package com.google.common.collect;

import java.util.Map.Entry;

public final class X1 extends x7 {
    public final x7 b;

    public X1(x7 x70) {
        super();
        this.b = x70;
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
        return new W1(((Map.Entry)object0));
    }
}

