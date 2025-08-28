package com.google.common.util.concurrent;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.z;

public final class x extends z {
    public final AtomicReferenceFieldUpdater b;
    public final AtomicIntegerFieldUpdater c;

    public x(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0) {
        super();
        this.b = atomicReferenceFieldUpdater0;
        this.c = atomicIntegerFieldUpdater0;
    }

    @Override  // kotlin.jvm.internal.z
    public final void g(w w0, Set set0) {
        while(!this.b.compareAndSet(w0, null, set0) && this.b.get(w0) == null) {
        }
    }

    @Override  // kotlin.jvm.internal.z
    public final int p(w w0) {
        return this.c.decrementAndGet(w0);
    }
}

