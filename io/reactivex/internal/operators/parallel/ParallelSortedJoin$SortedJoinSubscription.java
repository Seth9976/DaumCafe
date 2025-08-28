package io.reactivex.internal.operators.parallel;

import F7.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;

final class ParallelSortedJoin.SortedJoinSubscription extends AtomicInteger implements d {
    volatile boolean cancelled;
    final Comparator comparator;
    final c downstream;
    final AtomicReference error;
    final int[] indexes;
    final List[] lists;
    final AtomicInteger remaining;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x30527AF9756114D9L;
    final ParallelSortedJoin.SortedJoinInnerSubscriber[] subscribers;

    public ParallelSortedJoin.SortedJoinSubscription(c c0, int v, Comparator comparator0) {
        super();
        this.requested = new AtomicLong();
        this.remaining = new AtomicInteger();
        this.error = new AtomicReference();
        this.downstream = c0;
        this.comparator = comparator0;
        ParallelSortedJoin.SortedJoinInnerSubscriber[] arr_parallelSortedJoin$SortedJoinInnerSubscriber = new ParallelSortedJoin.SortedJoinInnerSubscriber[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_parallelSortedJoin$SortedJoinInnerSubscriber[v1] = new ParallelSortedJoin.SortedJoinInnerSubscriber(this, v1);
        }
        this.subscribers = arr_parallelSortedJoin$SortedJoinInnerSubscriber;
        this.lists = new List[v];
        this.indexes = new int[v];
        this.remaining.lazySet(v);
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.cancelAll();
            if(this.getAndIncrement() == 0) {
                Arrays.fill(this.lists, null);
            }
        }
    }

    public void cancelAll() {
        ParallelSortedJoin.SortedJoinInnerSubscriber[] arr_parallelSortedJoin$SortedJoinInnerSubscriber = this.subscribers;
        for(int v = 0; v < arr_parallelSortedJoin$SortedJoinInnerSubscriber.length; ++v) {
            arr_parallelSortedJoin$SortedJoinInnerSubscriber[v].cancel();
        }
    }

    public void drain() {
        int v3;
        if(this.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        List[] arr_list = this.lists;
        int[] arr_v = this.indexes;
        int v = 1;
    alab1:
        while(true) {
            long v1 = this.requested.get();
            long v2 = 0L;
            while(true) {
                v3 = 0;
                if(Long.compare(v2, v1) == 0) {
                    break;
                }
                if(this.cancelled) {
                    Arrays.fill(arr_list, null);
                    return;
                }
                Throwable throwable0 = (Throwable)this.error.get();
                if(throwable0 != null) {
                    this.cancelAll();
                    Arrays.fill(arr_list, null);
                    c0.onError(throwable0);
                    return;
                }
                int v4 = -1;
                Object object0 = null;
                while(v3 < arr_v.length) {
                    List list0 = arr_list[v3];
                    int v5 = arr_v[v3];
                    if(list0.size() != v5) {
                        if(object0 == null) {
                            object0 = list0.get(v5);
                        }
                        else {
                            Object object1 = list0.get(v5);
                            try {
                                if(this.comparator.compare(object0, object1) > 0) {
                                    goto label_44;
                                }
                                goto label_46;
                            }
                            catch(Throwable throwable1) {
                                io.reactivex.exceptions.c.throwIfFatal(throwable1);
                                this.cancelAll();
                                Arrays.fill(arr_list, null);
                                AtomicReference atomicReference0 = this.error;
                                while(!atomicReference0.compareAndSet(null, throwable1)) {
                                    if(atomicReference0.get() != null) {
                                        a.onError(throwable1);
                                        break;
                                    }
                                    if(false) {
                                        break;
                                    }
                                }
                                c0.onError(((Throwable)this.error.get()));
                                return;
                            }
                        label_44:
                            object0 = object1;
                        }
                        v4 = v3;
                    }
                label_46:
                    ++v3;
                }
                if(object0 == null) {
                    Arrays.fill(arr_list, null);
                    c0.onComplete();
                    return;
                }
                c0.onNext(object0);
                ++arr_v[v4];
                ++v2;
            }
            if(this.cancelled) {
                Arrays.fill(arr_list, null);
                return;
            }
            Throwable throwable2 = (Throwable)this.error.get();
            if(throwable2 != null) {
                this.cancelAll();
                Arrays.fill(arr_list, null);
                c0.onError(throwable2);
                return;
            }
            while(true) {
                if(v3 >= arr_v.length) {
                    break alab1;
                }
                if(arr_v[v3] != arr_list[v3].size()) {
                    if(v2 != 0L && v1 != 0x7FFFFFFFFFFFFFFFL) {
                        this.requested.addAndGet(-v2);
                    }
                    int v6 = this.get();
                    if(v6 == v) {
                        v6 = this.addAndGet(-v);
                        if(v6 == 0) {
                            return;
                        }
                    }
                    v = v6;
                    break;
                }
                ++v3;
            }
        }
        Arrays.fill(arr_list, null);
        c0.onComplete();
    }

    public void innerError(Throwable throwable0) {
        AtomicReference atomicReference0 = this.error;
        do {
            if(atomicReference0.compareAndSet(null, throwable0)) {
                this.drain();
                return;
            }
        }
        while(atomicReference0.get() == null);
        if(throwable0 != this.error.get()) {
            a.onError(throwable0);
        }
    }

    public void innerNext(List list0, int v) {
        this.lists[v] = list0;
        if(this.remaining.decrementAndGet() == 0) {
            this.drain();
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            if(this.remaining.get() == 0) {
                this.drain();
            }
        }
    }
}

