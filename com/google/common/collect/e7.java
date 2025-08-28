package com.google.common.collect;

import com.google.common.base.Q;

public final class e7 implements Q {
    public W6 apply(W6 w60) {
        return g7.immutableCell(w60.getColumnKey(), w60.getRowKey(), w60.getValue());
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.apply(((W6)object0));
    }
}

