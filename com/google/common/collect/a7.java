package com.google.common.collect;

import com.google.common.base.Q;

public final class a7 implements Q {
    public final d7 b;

    public a7(d7 d70) {
        super();
        this.b = d70;
    }

    public W6 apply(W6 w60) {
        Object object0 = w60.getRowKey();
        Object object1 = w60.getColumnKey();
        Object object2 = w60.getValue();
        return g7.immutableCell(object0, object1, this.b.c.apply(object2));
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.apply(((W6)object0));
    }
}

