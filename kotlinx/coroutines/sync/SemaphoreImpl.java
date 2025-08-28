package kotlinx.coroutines.sync;

import O7.f;
import U7.l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.L;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.C1;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;
import kotlinx.coroutines.selects.n;
import kotlinx.coroutines.u;

public class SemaphoreImpl implements d {
    private volatile int _availablePermits$volatile;
    public final int b;
    public final l c;
    public static final AtomicReferenceFieldUpdater d;
    private volatile long deqIdx$volatile;
    public static final AtomicLongFieldUpdater e;
    private volatile long enqIdx$volatile;
    public static final AtomicReferenceFieldUpdater f;
    public static final AtomicLongFieldUpdater g;
    public static final AtomicIntegerFieldUpdater h;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        SemaphoreImpl.d = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head$volatile");
        SemaphoreImpl.e = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx$volatile");
        SemaphoreImpl.f = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail$volatile");
        SemaphoreImpl.g = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx$volatile");
        SemaphoreImpl.h = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits$volatile");
    }

    public SemaphoreImpl(int v, int v1) {
        super();
        this.b = v;
        if(v <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + v).toString());
        }
        if(v1 < 0 || v1 > v) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + v).toString());
        }
        e e0 = new e(0L, null, 2);
        this.head$volatile = e0;
        this.tail$volatile = e0;
        this._availablePermits$volatile = v - v1;
        this.c = new l() {
            {
                SemaphoreImpl.this = semaphoreImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                SemaphoreImpl.this.release();
            }
        };
    }

    public final Object a(kotlin.coroutines.d d0) {
        s s0 = u.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0));
        try {
            if(!this.b(s0)) {
                while(true) {
                    do {
                        int v = SemaphoreImpl.h.getAndDecrement(this);
                    }
                    while(v > this.b);
                    if(v > 0) {
                        s0.resume(L.INSTANCE, this.c);
                        break;
                    }
                    A.checkNotNull(s0, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
                    if(this.b(s0)) {
                        break;
                    }
                }
            }
        }
        catch(Throwable throwable0) {
            s0.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw throwable0;
        }
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object access$acquireSlowPath(SemaphoreImpl semaphoreImpl0, kotlin.coroutines.d d0) {
        return semaphoreImpl0.a(d0);
    }

    @Override  // kotlinx.coroutines.sync.d
    public Object acquire(kotlin.coroutines.d d0) {
        do {
            int v = SemaphoreImpl.h.getAndDecrement(this);
        }
        while(v > this.b);
        if(v > 0) {
            return L.INSTANCE;
        }
        Object object0 = this.a(d0);
        return object0 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public final boolean b(C1 c10) {
        Object object0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = SemaphoreImpl.f;
        e e0 = (e)atomicReferenceFieldUpdater0.get(this);
        long v = SemaphoreImpl.g.getAndIncrement(this);
        SemaphoreImpl.addAcquireToQueue.createNewSegment.1 semaphoreImpl$addAcquireToQueue$createNewSegment$10 = SemaphoreImpl.addAcquireToQueue.createNewSegment.1.INSTANCE;
        long v1 = v / ((long)SemaphoreKt.access$getSEGMENT_SIZE$p());
    alab1:
        while(true) {
            object0 = kotlinx.coroutines.internal.f.findSegmentInternal(e0, v1, semaphoreImpl$addAcquireToQueue$createNewSegment$10);
            if(kotlinx.coroutines.internal.L.isClosed-impl(object0)) {
                break;
            }
            K k0 = kotlinx.coroutines.internal.L.getSegment-impl(object0);
            while(true) {
                K k1 = (K)atomicReferenceFieldUpdater0.get(this);
                if(k1.id >= k0.id) {
                    break alab1;
                }
                if(!k0.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, k1, k0)) {
                        if(!k1.decPointers$kotlinx_coroutines_core()) {
                            break alab1;
                        }
                        k1.remove();
                        break alab1;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == k1);
                if(k0.decPointers$kotlinx_coroutines_core()) {
                    k0.remove();
                }
            }
        }
        e e1 = (e)kotlinx.coroutines.internal.L.getSegment-impl(object0);
        int v2 = (int)(v % ((long)SemaphoreKt.access$getSEGMENT_SIZE$p()));
        AtomicReferenceArray atomicReferenceArray0 = e1.getAcquirers();
        do {
            if(atomicReferenceArray0.compareAndSet(v2, null, c10)) {
                c10.invokeOnCancellation(e1, v2);
                return true;
            }
        }
        while(atomicReferenceArray0.get(v2) == null);
        N n0 = SemaphoreKt.access$getPERMIT$p();
        N n1 = SemaphoreKt.access$getTAKEN$p();
        AtomicReferenceArray atomicReferenceArray1 = e1.getAcquirers();
        do {
            if(atomicReferenceArray1.compareAndSet(v2, n0, n1)) {
                if(c10 instanceof r) {
                    A.checkNotNull(c10, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
                    ((r)c10).resume(L.INSTANCE, this.c);
                    return true;
                }
                if(!(c10 instanceof n)) {
                    throw new IllegalStateException(("unexpected: " + c10).toString());
                }
                ((n)c10).selectInRegistrationPhase(L.INSTANCE);
                return true;
            }
        }
        while(atomicReferenceArray1.get(v2) == n0);
        return false;
    }

    @Override  // kotlinx.coroutines.sync.d
    public int getAvailablePermits() {
        return Math.max(SemaphoreImpl.h.get(this), 0);
    }

    @Override  // kotlinx.coroutines.sync.d
    public void release() {
        Object object0;
        int v1;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0;
        while(true) {
            atomicIntegerFieldUpdater0 = SemaphoreImpl.h;
            int v = atomicIntegerFieldUpdater0.getAndIncrement(this);
            v1 = this.b;
            if(v >= v1) {
                break;
            }
            if(v >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = SemaphoreImpl.d;
            e e0 = (e)atomicReferenceFieldUpdater0.get(this);
            long v2 = SemaphoreImpl.e.getAndIncrement(this);
            long v3 = v2 / ((long)SemaphoreKt.access$getSEGMENT_SIZE$p());
            SemaphoreImpl.tryResumeNextFromQueue.createNewSegment.1 semaphoreImpl$tryResumeNextFromQueue$createNewSegment$10 = SemaphoreImpl.tryResumeNextFromQueue.createNewSegment.1.INSTANCE;
        alab1:
            while(true) {
                object0 = kotlinx.coroutines.internal.f.findSegmentInternal(e0, v3, semaphoreImpl$tryResumeNextFromQueue$createNewSegment$10);
                if(kotlinx.coroutines.internal.L.isClosed-impl(object0)) {
                    break;
                }
                K k0 = kotlinx.coroutines.internal.L.getSegment-impl(object0);
                while(true) {
                    K k1 = (K)atomicReferenceFieldUpdater0.get(this);
                    if(k1.id >= k0.id) {
                        break alab1;
                    }
                    if(!k0.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    do {
                        if(atomicReferenceFieldUpdater0.compareAndSet(this, k1, k0)) {
                            if(k1.decPointers$kotlinx_coroutines_core()) {
                                k1.remove();
                            }
                            break alab1;
                        }
                    }
                    while(atomicReferenceFieldUpdater0.get(this) == k1);
                    if(k0.decPointers$kotlinx_coroutines_core()) {
                        k0.remove();
                    }
                }
            }
            e e1 = (e)kotlinx.coroutines.internal.L.getSegment-impl(object0);
            e1.cleanPrev();
            boolean z = false;
            if(Long.compare(e1.id, v3) <= 0) {
                int v4 = (int)(v2 % ((long)SemaphoreKt.access$getSEGMENT_SIZE$p()));
                Object object1 = e1.getAcquirers().getAndSet(v4, SemaphoreKt.access$getPERMIT$p());
                if(object1 == null) {
                    int v5 = SemaphoreKt.access$getMAX_SPIN_CYCLES$p();
                    int v6 = 0;
                    while(v6 < v5) {
                        if(e1.getAcquirers().get(v4) != SemaphoreKt.access$getTAKEN$p()) {
                            ++v6;
                            continue;
                        }
                        z = true;
                        goto label_62;
                    }
                    N n0 = SemaphoreKt.access$getPERMIT$p();
                    N n1 = SemaphoreKt.access$getBROKEN$p();
                    AtomicReferenceArray atomicReferenceArray0 = e1.getAcquirers();
                    do {
                        if(atomicReferenceArray0.compareAndSet(v4, n0, n1)) {
                            z = true;
                            break;
                        }
                    }
                    while(atomicReferenceArray0.get(v4) == n0);
                    z = !z;
                }
                else if(object1 != SemaphoreKt.access$getCANCELLED$p()) {
                    if(object1 instanceof r) {
                        A.checkNotNull(object1, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
                        Object object2 = ((r)object1).tryResume(L.INSTANCE, null, this.c);
                        if(object2 != null) {
                            ((r)object1).completeResume(object2);
                            z = true;
                        }
                    }
                    else {
                        if(!(object1 instanceof n)) {
                            throw new IllegalStateException(("unexpected: " + object1).toString());
                        }
                        z = ((n)object1).trySelect(this, L.INSTANCE);
                    }
                }
            }
        label_62:
            if(z) {
                return;
            }
        }
        do {
            int v7 = atomicIntegerFieldUpdater0.get(this);
        }
        while(v7 > v1 && !atomicIntegerFieldUpdater0.compareAndSet(this, v7, v1));
        throw new IllegalStateException(("The number of released permits cannot be greater than " + v1).toString());
    }

    @Override  // kotlinx.coroutines.sync.d
    public boolean tryAcquire() {
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = SemaphoreImpl.h;
            int v = atomicIntegerFieldUpdater0.get(this);
            int v1 = this.b;
            if(v > v1) {
                do {
                    int v2 = atomicIntegerFieldUpdater0.get(this);
                }
                while(v2 > v1 && !atomicIntegerFieldUpdater0.compareAndSet(this, v2, v1));
            }
            else {
                if(v <= 0) {
                    return false;
                }
                if(atomicIntegerFieldUpdater0.compareAndSet(this, v, v - 1)) {
                    break;
                }
            }
        }
        return true;
    }
}

