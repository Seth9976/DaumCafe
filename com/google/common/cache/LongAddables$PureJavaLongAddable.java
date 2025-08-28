package com.google.common.cache;

import java.util.concurrent.atomic.AtomicLong;

final class LongAddables.PureJavaLongAddable extends AtomicLong implements l0 {
    private LongAddables.PureJavaLongAddable() {
        super();
    }

    public LongAddables.PureJavaLongAddable(m0 m00) {
        this();
    }

    @Override  // com.google.common.cache.l0
    public void add(long v) {
        this.getAndAdd(v);
    }

    @Override  // com.google.common.cache.l0
    public void increment() {
        this.getAndIncrement();
    }

    @Override  // com.google.common.cache.l0
    public long sum() {
        return this.get();
    }
}

