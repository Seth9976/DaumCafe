package com.google.common.cache;

public final class h0 extends C {
    public p0 b;
    public p0 c;

    @Override  // com.google.common.cache.C
    public p0 getNextInWriteQueue() {
        return this.b;
    }

    @Override  // com.google.common.cache.C
    public p0 getPreviousInWriteQueue() {
        return this.c;
    }

    @Override  // com.google.common.cache.C
    public long getWriteTime() {
        return 0x7FFFFFFFFFFFFFFFL;
    }

    @Override  // com.google.common.cache.C
    public void setNextInWriteQueue(p0 p00) {
        this.b = p00;
    }

    @Override  // com.google.common.cache.C
    public void setPreviousInWriteQueue(p0 p00) {
        this.c = p00;
    }

    @Override  // com.google.common.cache.C
    public void setWriteTime(long v) {
    }
}

