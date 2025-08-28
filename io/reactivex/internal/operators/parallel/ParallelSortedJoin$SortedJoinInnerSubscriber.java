package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class ParallelSortedJoin.SortedJoinInnerSubscriber extends AtomicReference implements o {
    final int index;
    final ParallelSortedJoin.SortedJoinSubscription parent;
    private static final long serialVersionUID = 6751017204873808094L;

    public ParallelSortedJoin.SortedJoinInnerSubscriber(ParallelSortedJoin.SortedJoinSubscription parallelSortedJoin$SortedJoinSubscription0, int v) {
        super();
        this.parent = parallelSortedJoin$SortedJoinSubscription0;
        this.index = v;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // v7.o
    public void onComplete() {
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.parent.innerError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.onNext(((List)object0));
    }

    public void onNext(List list0) {
        this.parent.innerNext(list0, this.index);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
    }
}

