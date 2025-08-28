package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;

final class MaybeMergeArray.MpscFillOnceSimpleQueue extends AtomicReferenceArray implements x0 {
    int consumerIndex;
    final AtomicInteger producerIndex;
    private static final long serialVersionUID = -7969063454040569579L;

    public MaybeMergeArray.MpscFillOnceSimpleQueue(int v) {
        super(v);
        this.producerIndex = new AtomicInteger();
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public void clear() {
        while(this.poll() != null && !this.isEmpty()) {
        }
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public int consumerIndex() {
        return this.consumerIndex;
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public void drop() {
        int v = this.consumerIndex;
        this.lazySet(v, null);
        this.consumerIndex = v + 1;
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public boolean isEmpty() {
        return this.consumerIndex == this.producerIndex();
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public boolean offer(Object object0) {
        N.requireNonNull(object0, "value is null");
        int v = this.producerIndex.getAndIncrement();
        if(v < this.length()) {
            this.lazySet(v, object0);
            return true;
        }
        return false;
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public Object peek() {
        int v = this.consumerIndex;
        return v == this.length() ? null : this.get(v);
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public Object poll() {
        int v = this.consumerIndex;
        if(v == this.length()) {
            return null;
        }
        AtomicInteger atomicInteger0 = this.producerIndex;
        do {
            Object object0 = this.get(v);
            if(object0 != null) {
                this.consumerIndex = v + 1;
                this.lazySet(v, null);
                return object0;
            }
        }
        while(atomicInteger0.get() != v);
        return null;
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public int producerIndex() {
        return this.producerIndex.get();
    }
}

