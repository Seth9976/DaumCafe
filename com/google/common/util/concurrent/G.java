package com.google.common.util.concurrent;

import com.bumptech.glide.h;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class g extends h {
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;
    public final AtomicReferenceFieldUpdater f;

    public g(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4) {
        super();
        this.b = atomicReferenceFieldUpdater0;
        this.c = atomicReferenceFieldUpdater1;
        this.d = atomicReferenceFieldUpdater2;
        this.e = atomicReferenceFieldUpdater3;
        this.f = atomicReferenceFieldUpdater4;
    }

    @Override  // com.bumptech.glide.h
    public final void W(q q0, q q1) {
        this.c.lazySet(q0, q1);
    }

    @Override  // com.bumptech.glide.h
    public final void Y(q q0, Thread thread0) {
        this.b.lazySet(q0, thread0);
    }

    @Override  // com.bumptech.glide.h
    public final boolean h(r r0, f f0, f f1) {
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = this.e;
            if(atomicReferenceFieldUpdater0.compareAndSet(r0, f0, f1)) {
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(r0) == f0);
        return false;
    }

    @Override  // com.bumptech.glide.h
    public final boolean j(r r0, Object object0, Object object1) {
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = this.f;
            if(atomicReferenceFieldUpdater0.compareAndSet(r0, object0, object1)) {
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(r0) == object0);
        return false;
    }

    @Override  // com.bumptech.glide.h
    public final boolean l(r r0, q q0, q q1) {
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = this.d;
            if(atomicReferenceFieldUpdater0.compareAndSet(r0, q0, q1)) {
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(r0) == q0);
        return false;
    }

    @Override  // com.bumptech.glide.h
    public final f x(r r0) {
        return (f)this.e.getAndSet(r0, f.d);
    }

    @Override  // com.bumptech.glide.h
    public final q y(r r0) {
        return (q)this.d.getAndSet(r0, q.c);
    }
}

