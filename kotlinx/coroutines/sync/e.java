package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.m;
import kotlinx.coroutines.internal.K;

public final class e extends K {
    public final AtomicReferenceArray e;

    public e(long v, e e0, int v1) {
        super(v, e0, v1);
        this.e = new AtomicReferenceArray(SemaphoreKt.f);
    }

    public final boolean cas(int v, Object object0, Object object1) {
        AtomicReferenceArray atomicReferenceArray0 = this.getAcquirers();
        do {
            if(atomicReferenceArray0.compareAndSet(v, object0, object1)) {
                return true;
            }
        }
        while(atomicReferenceArray0.get(v) == object0);
        return false;
    }

    public final Object get(int v) {
        return this.getAcquirers().get(v);
    }

    public final AtomicReferenceArray getAcquirers() {
        return this.e;
    }

    public final Object getAndSet(int v, Object object0) {
        return this.getAcquirers().getAndSet(v, object0);
    }

    @Override  // kotlinx.coroutines.internal.K
    public int getNumberOfSlots() {
        return SemaphoreKt.f;
    }

    @Override  // kotlinx.coroutines.internal.K
    public void onCancellation(int v, Throwable throwable0, m m0) {
        this.getAcquirers().set(v, SemaphoreKt.e);
        this.onSlotCleaned();
    }

    public final void set(int v, Object object0) {
        this.getAcquirers().set(v, object0);
    }

    @Override
    public String toString() {
        return "SemaphoreSegment[id=" + this.id + ", hashCode=" + this.hashCode() + ']';
    }
}

