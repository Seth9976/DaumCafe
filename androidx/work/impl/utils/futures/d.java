package androidx.work.impl.utils.futures;

import com.bumptech.glide.h;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class d extends h {
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;
    public final AtomicReferenceFieldUpdater f;

    public d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4) {
        super();
        this.b = atomicReferenceFieldUpdater0;
        this.c = atomicReferenceFieldUpdater1;
        this.d = atomicReferenceFieldUpdater2;
        this.e = atomicReferenceFieldUpdater3;
        this.f = atomicReferenceFieldUpdater4;
    }

    @Override  // com.bumptech.glide.h
    public final void V(g g0, g g1) {
        this.c.lazySet(g0, g1);
    }

    @Override  // com.bumptech.glide.h
    public final void X(g g0, Thread thread0) {
        this.b.lazySet(g0, thread0);
    }

    @Override  // com.bumptech.glide.h
    public final boolean g(androidx.work.impl.utils.futures.h h0, c c0, c c1) {
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = this.e;
            if(atomicReferenceFieldUpdater0.compareAndSet(h0, c0, c1)) {
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(h0) == c0);
        return false;
    }

    @Override  // com.bumptech.glide.h
    public final boolean i(androidx.work.impl.utils.futures.h h0, Object object0, Object object1) {
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = this.f;
            if(atomicReferenceFieldUpdater0.compareAndSet(h0, object0, object1)) {
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(h0) == object0);
        return false;
    }

    @Override  // com.bumptech.glide.h
    public final boolean k(androidx.work.impl.utils.futures.h h0, g g0, g g1) {
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = this.d;
            if(atomicReferenceFieldUpdater0.compareAndSet(h0, g0, g1)) {
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(h0) == g0);
        return false;
    }
}

