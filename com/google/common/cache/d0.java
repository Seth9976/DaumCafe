package com.google.common.cache;

public final class d0 extends b0 {
    public volatile long e;
    public p0 f;
    public p0 g;

    @Override  // com.google.common.cache.b0
    public p0 getNextInWriteQueue() {
        return this.f;
    }

    @Override  // com.google.common.cache.b0
    public p0 getPreviousInWriteQueue() {
        return this.g;
    }

    @Override  // com.google.common.cache.b0
    public long getWriteTime() {
        return this.e;
    }

    @Override  // com.google.common.cache.b0
    public void setNextInWriteQueue(p0 p00) {
        this.f = p00;
    }

    @Override  // com.google.common.cache.b0
    public void setPreviousInWriteQueue(p0 p00) {
        this.g = p00;
    }

    @Override  // com.google.common.cache.b0
    public void setWriteTime(long v) {
        this.e = v;
    }
}

