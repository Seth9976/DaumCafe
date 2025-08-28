package io.reactivex.internal.operators.maybe;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

final class MaybeMergeArray.ClqSimpleQueue extends ConcurrentLinkedQueue implements x0 {
    int consumerIndex;
    final AtomicInteger producerIndex;
    private static final long serialVersionUID = 0xC823B63EA389DC5BL;

    public MaybeMergeArray.ClqSimpleQueue() {
        super();
        this.producerIndex = new AtomicInteger();
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public int consumerIndex() {
        return this.consumerIndex;
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public void drop() {
        this.poll();
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public boolean offer(Object object0) {
        this.producerIndex.getAndIncrement();
        return super.offer(object0);
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public Object poll() {
        Object object0 = super.poll();
        if(object0 != null) {
            ++this.consumerIndex;
        }
        return object0;
    }

    @Override  // io.reactivex.internal.operators.maybe.x0
    public int producerIndex() {
        return this.producerIndex.get();
    }
}

