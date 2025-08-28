package com.google.common.cache;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

public class b0 extends WeakReference implements p0 {
    public final int b;
    public final p0 c;
    public volatile X d;

    public b0(int v, p0 p00, Object object0, ReferenceQueue referenceQueue0) {
        super(object0, referenceQueue0);
        this.d = k0.y;
        this.b = v;
        this.c = p00;
    }

    @Override  // com.google.common.cache.p0
    public long getAccessTime() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.cache.p0
    public int getHash() {
        return this.b;
    }

    @Override  // com.google.common.cache.p0
    public Object getKey() {
        return this.get();
    }

    @Override  // com.google.common.cache.p0
    public p0 getNext() {
        return this.c;
    }

    @Override  // com.google.common.cache.p0
    public p0 getNextInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.cache.p0
    public p0 getNextInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.cache.p0
    public p0 getPreviousInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.cache.p0
    public p0 getPreviousInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.cache.p0
    public X getValueReference() {
        return this.d;
    }

    @Override  // com.google.common.cache.p0
    public long getWriteTime() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.cache.p0
    public void setAccessTime(long v) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.cache.p0
    public void setNextInAccessQueue(p0 p00) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.cache.p0
    public void setNextInWriteQueue(p0 p00) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.cache.p0
    public void setPreviousInAccessQueue(p0 p00) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.cache.p0
    public void setPreviousInWriteQueue(p0 p00) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.cache.p0
    public void setValueReference(X x0) {
        this.d = x0;
    }

    @Override  // com.google.common.cache.p0
    public void setWriteTime(long v) {
        throw new UnsupportedOperationException();
    }
}

