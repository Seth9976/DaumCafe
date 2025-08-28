package com.google.common.cache;

public final class V extends T {
    public volatile long f;
    public p0 g;
    public p0 h;

    @Override  // com.google.common.cache.C
    public p0 getNextInWriteQueue() {
        return this.g;
    }

    @Override  // com.google.common.cache.C
    public p0 getPreviousInWriteQueue() {
        return this.h;
    }

    @Override  // com.google.common.cache.C
    public long getWriteTime() {
        return this.f;
    }

    @Override  // com.google.common.cache.C
    public void setNextInWriteQueue(p0 p00) {
        this.g = p00;
    }

    @Override  // com.google.common.cache.C
    public void setPreviousInWriteQueue(p0 p00) {
        this.h = p00;
    }

    @Override  // com.google.common.cache.C
    public void setWriteTime(long v) {
        this.f = v;
    }
}

