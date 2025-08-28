package io.reactivex.internal.operators.flowable;

import A7.d;
import C7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.M;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import v7.Q;

final class FlowableSequenceEqualSingle.EqualCoordinator extends AtomicInteger implements b, X2 {
    final d comparer;
    final Q downstream;
    final AtomicThrowable error;
    final FlowableSequenceEqual.EqualSubscriber first;
    final FlowableSequenceEqual.EqualSubscriber second;
    private static final long serialVersionUID = -6178010334400373240L;
    Object v1;
    Object v2;

    public FlowableSequenceEqualSingle.EqualCoordinator(Q q0, int v, d d0) {
        super();
        this.downstream = q0;
        this.comparer = d0;
        this.first = new FlowableSequenceEqual.EqualSubscriber(this, v);
        this.second = new FlowableSequenceEqual.EqualSubscriber(this, v);
        this.error = new AtomicThrowable();
    }

    public void cancelAndClear() {
        this.first.cancel();
        this.first.clear();
        this.second.cancel();
        this.second.clear();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.first.cancel();
        this.second.cancel();
        if(this.getAndIncrement() == 0) {
            this.first.clear();
            this.second.clear();
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.X2
    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        int v = 1;
        do {
            o o0 = this.first.queue;
            o o1 = this.second.queue;
            if(o0 == null || o1 == null) {
                if(this.isDisposed()) {
                    this.first.clear();
                    this.second.clear();
                    return;
                }
                if(((Throwable)this.error.get()) != null) {
                    this.cancelAndClear();
                    Throwable throwable7 = this.error.terminate();
                    this.downstream.onError(throwable7);
                    return;
                }
            }
            else {
                while(true) {
                    if(this.isDisposed()) {
                        this.first.clear();
                        this.second.clear();
                        return;
                    }
                    if(((Throwable)this.error.get()) != null) {
                        this.cancelAndClear();
                        Throwable throwable0 = this.error.terminate();
                        this.downstream.onError(throwable0);
                        return;
                    }
                    boolean z = this.first.done;
                    Object object0 = this.v1;
                    if(object0 == null) {
                        try {
                            object0 = o0.poll();
                            this.v1 = object0;
                        }
                        catch(Throwable throwable1) {
                            c.throwIfFatal(throwable1);
                            this.cancelAndClear();
                            this.error.addThrowable(throwable1);
                            Throwable throwable2 = this.error.terminate();
                            this.downstream.onError(throwable2);
                            return;
                        }
                    }
                    int v1 = 0;
                    int v2 = object0 == null ? 1 : 0;
                    boolean z1 = this.second.done;
                    Object object1 = this.v2;
                    if(object1 == null) {
                        try {
                            object1 = o1.poll();
                            this.v2 = object1;
                        }
                        catch(Throwable throwable3) {
                            c.throwIfFatal(throwable3);
                            this.cancelAndClear();
                            this.error.addThrowable(throwable3);
                            Throwable throwable4 = this.error.terminate();
                            this.downstream.onError(throwable4);
                            return;
                        }
                    }
                    if(object1 == null) {
                        v1 = 1;
                    }
                    if(z && z1 && v2 != 0 && v1 != 0) {
                        this.downstream.onSuccess(Boolean.TRUE);
                        return;
                    }
                    if(z && z1 && v2 != v1) {
                        this.cancelAndClear();
                        this.downstream.onSuccess(Boolean.FALSE);
                        return;
                    }
                    if(v2 != 0 || v1 != 0) {
                        break;
                    }
                    try {
                        if(!((M)this.comparer).test(object0, object1)) {
                            goto label_62;
                        }
                        goto label_65;
                    }
                    catch(Throwable throwable5) {
                        c.throwIfFatal(throwable5);
                        this.cancelAndClear();
                        this.error.addThrowable(throwable5);
                        Throwable throwable6 = this.error.terminate();
                        this.downstream.onError(throwable6);
                        return;
                    }
                label_62:
                    this.cancelAndClear();
                    this.downstream.onSuccess(Boolean.FALSE);
                    return;
                label_65:
                    this.v1 = null;
                    this.v2 = null;
                    this.first.request();
                    this.second.request();
                }
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    @Override  // io.reactivex.internal.operators.flowable.X2
    public void innerError(Throwable throwable0) {
        if(this.error.addThrowable(throwable0)) {
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.first.get() == SubscriptionHelper.CANCELLED;
    }

    public void subscribe(oe.b b0, oe.b b1) {
        b0.subscribe(this.first);
        b1.subscribe(this.second);
    }
}

