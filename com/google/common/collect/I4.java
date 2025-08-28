package com.google.common.collect;

import com.google.common.base.Q;

public final class i4 implements p4 {
    public final Q a;

    public i4(Q q0) {
        super();
        this.a = q0;
    }

    @Override  // com.google.common.collect.p4
    public Object transformEntry(Object object0, Object object1) {
        return this.a.apply(object1);
    }
}

