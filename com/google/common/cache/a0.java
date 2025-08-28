package com.google.common.cache;

public final class a0 extends b0 {
    public volatile long e;
    public p0 f;
    public p0 g;
    public volatile long h;
    public p0 i;
    public p0 j;

    @Override  // com.google.common.cache.b0
    public long getAccessTime() {
        return this.e;
    }

    @Override  // com.google.common.cache.b0
    public p0 getNextInAccessQueue() {
        return this.f;
    }

    @Override  // com.google.common.cache.b0
    public p0 getNextInWriteQueue() {
        return this.i;
    }

    @Override  // com.google.common.cache.b0
    public p0 getPreviousInAccessQueue() {
        return this.g;
    }

    @Override  // com.google.common.cache.b0
    public p0 getPreviousInWriteQueue() {
        return this.j;
    }

    @Override  // com.google.common.cache.b0
    public long getWriteTime() {
        return this.h;
    }

    @Override  // com.google.common.cache.b0
    public void setAccessTime(long v) {
        this.e = v;
    }

    @Override  // com.google.common.cache.b0
    public void setNextInAccessQueue(p0 p00) {
        this.f = p00;
    }

    @Override  // com.google.common.cache.b0
    public void setNextInWriteQueue(p0 p00) {
        this.i = p00;
    }

    @Override  // com.google.common.cache.b0
    public void setPreviousInAccessQueue(p0 p00) {
        this.g = p00;
    }

    @Override  // com.google.common.cache.b0
    public void setPreviousInWriteQueue(p0 p00) {
        this.j = p00;
    }

    @Override  // com.google.common.cache.b0
    public void setWriteTime(long v) {
        this.h = v;
    }
}

