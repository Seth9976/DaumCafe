package com.google.common.collect;

import java.util.Map.Entry;
import java.util.Objects;

public final class Z1 extends x7 {
    public final x7 b;
    public Object c;
    public x7 d;

    public Z1(ImmutableMultimap immutableMultimap0) {
        super();
        this.b = immutableMultimap0.map.entrySet().iterator();
        this.c = null;
        this.d = O2.e;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean hasNext() {
        return this.d.hasNext() || this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        if(!this.d.hasNext()) {
            Object object0 = this.b.next();
            this.c = ((Map.Entry)object0).getKey();
            this.d = ((ImmutableCollection)((Map.Entry)object0).getValue()).iterator();
        }
        Object object1 = this.c;
        Objects.requireNonNull(object1);
        Object object2 = this.d.next();
        return T4.immutableEntry(object1, object2);
    }
}

