package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

public final class g0 extends c0 {
    public final int c;

    public g0(int v, p0 p00, Object object0, ReferenceQueue referenceQueue0) {
        super(referenceQueue0, object0, p00);
        this.c = v;
    }

    @Override  // com.google.common.cache.c0
    public X copyFor(ReferenceQueue referenceQueue0, Object object0, p0 p00) {
        return new g0(this.c, p00, object0, referenceQueue0);
    }

    @Override  // com.google.common.cache.c0
    public int getWeight() {
        return this.c;
    }
}

