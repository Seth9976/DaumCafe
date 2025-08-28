package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

public final class k4 extends o4 {
    public final l4 b;

    public k4(l4 l40) {
        this.b = l40;
        super();
    }

    @Override  // com.google.common.collect.o4
    public final Map a() {
        return this.b;
    }

    @Override
    public Iterator iterator() {
        return new K2(this.b.b().iterator(), this.b.f, 1);
    }
}

