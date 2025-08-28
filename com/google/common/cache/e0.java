package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

public final class e0 extends P {
    public final int c;

    public e0(int v, p0 p00, Object object0, ReferenceQueue referenceQueue0) {
        super(referenceQueue0, object0, p00);
        this.c = v;
    }

    @Override  // com.google.common.cache.P
    public X copyFor(ReferenceQueue referenceQueue0, Object object0, p0 p00) {
        return new e0(this.c, p00, object0, referenceQueue0);
    }

    @Override  // com.google.common.cache.P
    public int getWeight() {
        return this.c;
    }
}

