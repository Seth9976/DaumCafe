package com.google.common.collect;

import com.google.common.base.k0;

public final class u5 implements k0 {
    public final v5 b;

    public u5(v5 v50) {
        super();
        this.b = v50;
    }

    public boolean apply(i5 i50) {
        Object object0 = i50.getElement();
        return this.b.c.apply(object0);
    }

    @Override  // com.google.common.base.k0
    public boolean apply(Object object0) {
        return this.apply(((i5)object0));
    }
}

