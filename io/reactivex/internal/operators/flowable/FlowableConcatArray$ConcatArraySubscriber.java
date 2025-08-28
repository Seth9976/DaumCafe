package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import oe.b;
import oe.c;
import oe.d;
import v7.o;

final class FlowableConcatArray.ConcatArraySubscriber extends SubscriptionArbiter implements o {
    final boolean delayError;
    final c downstream;
    List errors;
    int index;
    long produced;
    private static final long serialVersionUID = 0x8EC7D092AACEAF54L;
    final b[] sources;
    final AtomicInteger wip;

    public FlowableConcatArray.ConcatArraySubscriber(b[] arr_b, boolean z, c c0) {
        super(false);
        this.downstream = c0;
        this.sources = arr_b;
        this.delayError = z;
        this.wip = new AtomicInteger();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.wip.getAndIncrement() == 0) {
            b[] arr_b = this.sources;
            int v = this.index;
            while(true) {
                if(v == arr_b.length) {
                    List list0 = this.errors;
                    if(list0 != null) {
                        if(list0.size() == 1) {
                            Throwable throwable0 = (Throwable)list0.get(0);
                            this.downstream.onError(throwable0);
                            return;
                        }
                        CompositeException compositeException0 = new CompositeException(list0);
                        this.downstream.onError(compositeException0);
                        return;
                    }
                    this.downstream.onComplete();
                    return;
                }
                b b0 = arr_b[v];
                if(b0 == null) {
                    NullPointerException nullPointerException0 = new NullPointerException("A Publisher entry is null");
                    if(this.delayError) {
                        List list1 = this.errors;
                        if(list1 == null) {
                            list1 = new ArrayList(arr_b.length - v + 1);
                            this.errors = list1;
                        }
                        list1.add(nullPointerException0);
                        ++v;
                        continue;
                    }
                    this.downstream.onError(nullPointerException0);
                    return;
                }
                long v1 = this.produced;
                if(v1 != 0L) {
                    this.produced = 0L;
                    this.produced(v1);
                }
                b0.subscribe(this);
                ++v;
                this.index = v;
                if(this.wip.decrementAndGet() == 0) {
                    break;
                }
            }
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.delayError) {
            List list0 = this.errors;
            if(list0 == null) {
                list0 = new ArrayList(this.sources.length - this.index + 1);
                this.errors = list0;
            }
            list0.add(throwable0);
            this.onComplete();
            return;
        }
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        ++this.produced;
        this.downstream.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        this.setSubscription(d0);
    }
}

