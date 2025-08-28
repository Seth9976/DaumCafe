package com.google.common.cache;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

public class c0 extends WeakReference implements X {
    public final p0 b;

    public c0(ReferenceQueue referenceQueue0, Object object0, p0 p00) {
        super(object0, referenceQueue0);
        this.b = p00;
    }

    @Override  // com.google.common.cache.X
    public X copyFor(ReferenceQueue referenceQueue0, Object object0, p0 p00) {
        return new c0(referenceQueue0, object0, p00);
    }

    @Override  // com.google.common.cache.X
    public p0 getEntry() {
        return this.b;
    }

    @Override  // com.google.common.cache.X
    public int getWeight() {
        return 1;
    }

    @Override  // com.google.common.cache.X
    public boolean isActive() {
        return true;
    }

    @Override  // com.google.common.cache.X
    public boolean isLoading() {
        return false;
    }

    @Override  // com.google.common.cache.X
    public void notifyNewValue(Object object0) {
    }

    @Override  // com.google.common.cache.X
    public Object waitForValue() {
        return this.get();
    }
}

