package com.google.common.collect;

import com.google.common.base.k0;
import java.util.Map.Entry;

public final class q4 implements k0 {
    public final k0 b;

    public q4(k0 k00) {
        super();
        this.b = k00;
    }

    @Override  // com.google.common.base.k0
    public boolean apply(Object object0) {
        return this.apply(((Map.Entry)object0));
    }

    public boolean apply(Map.Entry map$Entry0) {
        Map.Entry map$Entry1 = T4.immutableEntry(map$Entry0.getValue(), map$Entry0.getKey());
        return this.b.apply(map$Entry1);
    }
}

