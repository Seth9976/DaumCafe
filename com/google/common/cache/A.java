package com.google.common.cache;

public final class a implements b {
    public final l0 a;
    public final l0 b;
    public final l0 c;
    public final l0 d;
    public final l0 e;
    public final l0 f;

    public a() {
        super();
        this.a = o0.create();
        this.b = o0.create();
        this.c = o0.create();
        this.d = o0.create();
        this.e = o0.create();
        this.f = o0.create();
    }

    public static long a(long v) {
        return v >= 0L ? v : 0x7FFFFFFFFFFFFFFFL;
    }

    public void incrementBy(b b0) {
        w w0 = b0.snapshot();
        this.a.add(w0.hitCount());
        this.b.add(w0.missCount());
        this.c.add(w0.loadSuccessCount());
        this.d.add(w0.loadExceptionCount());
        this.e.add(w0.totalLoadTime());
        this.f.add(w0.evictionCount());
    }

    @Override  // com.google.common.cache.b
    public void recordEviction() {
        this.f.increment();
    }

    @Override  // com.google.common.cache.b
    public void recordHits(int v) {
        this.a.add(((long)v));
    }

    @Override  // com.google.common.cache.b
    public void recordLoadException(long v) {
        this.d.increment();
        this.e.add(v);
    }

    @Override  // com.google.common.cache.b
    public void recordLoadSuccess(long v) {
        this.c.increment();
        this.e.add(v);
    }

    @Override  // com.google.common.cache.b
    public void recordMisses(int v) {
        this.b.add(((long)v));
    }

    @Override  // com.google.common.cache.b
    public w snapshot() {
        return new w(a.a(this.a.sum()), a.a(this.b.sum()), a.a(this.c.sum()), a.a(this.d.sum()), a.a(this.e.sum()), a.a(this.f.sum()));
    }
}

