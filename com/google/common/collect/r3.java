package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

public final class R3 extends v3 implements L3 {
    public volatile Object d;

    public R3(ReferenceQueue referenceQueue0, Object object0, int v, R3 r30) {
        super(referenceQueue0, object0, v, r30);
        this.d = null;
    }

    @Override  // com.google.common.collect.v3, com.google.common.collect.L3
    public Object getValue() {
        return this.d;
    }
}

