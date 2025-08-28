package com.google.common.collect;

import java.util.Collection;
import java.util.Map.Entry;

public final class R6 extends s1 {
    public final Map.Entry b;
    public final S6 c;

    public R6(S6 s60, Map.Entry map$Entry0) {
        super();
        this.c = s60;
        this.b = map$Entry0;
    }

    @Override  // com.google.common.collect.s1
    public final Map.Entry a() {
        return this.b;
    }

    @Override  // com.google.common.collect.w1
    public final Object delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.s1
    public Object getValue() {
        return this.getValue();
    }

    public Collection getValue() {
        Collection collection0 = (Collection)this.b.getValue();
        return V6.c(((Synchronized.SynchronizedAsMapEntries)this.c.d).mutex, collection0);
    }
}

