package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

public final class z implements X {
    @Override  // com.google.common.cache.X
    public X copyFor(ReferenceQueue referenceQueue0, Object object0, p0 p00) {
        return this;
    }

    @Override  // com.google.common.cache.X
    public Object get() {
        return null;
    }

    @Override  // com.google.common.cache.X
    public p0 getEntry() {
        return null;
    }

    @Override  // com.google.common.cache.X
    public int getWeight() {
        return 0;
    }

    @Override  // com.google.common.cache.X
    public boolean isActive() {
        return false;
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
        return null;
    }
}

