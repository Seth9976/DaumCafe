package com.google.common.hash;

import java.util.concurrent.atomic.AtomicLong;

final class LongAddables.PureJavaLongAddable extends AtomicLong implements J {
    private LongAddables.PureJavaLongAddable() {
        super();
    }

    public LongAddables.PureJavaLongAddable(K k0) {
        this();
    }

    @Override  // com.google.common.hash.J
    public void add(long v) {
        this.getAndAdd(v);
    }

    @Override  // com.google.common.hash.J
    public void increment() {
        this.getAndIncrement();
    }

    @Override  // com.google.common.hash.J
    public long sum() {
        return this.get();
    }
}

