package io.reactivex.internal.operators.parallel;

import java.util.concurrent.atomic.AtomicInteger;

final class ParallelReduceFull.SlotPair extends AtomicInteger {
    Object first;
    final AtomicInteger releaseIndex;
    Object second;
    private static final long serialVersionUID = 0x693E266F84553F6L;

    public ParallelReduceFull.SlotPair() {
        super();
        this.releaseIndex = new AtomicInteger();
    }

    public boolean releaseSlot() {
        return this.releaseIndex.incrementAndGet() == 2;
    }

    public int tryAcquireSlot() {
        int v;
        do {
            v = this.get();
            if(v >= 2) {
                return -1;
            }
        }
        while(!this.compareAndSet(v, v + 1));
        return v;
    }
}

