package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oe.c;
import oe.d;
import v7.o;

final class FlowableRefCount.RefCountSubscriber extends AtomicBoolean implements d, o {
    final FlowableRefCount.RefConnection connection;
    final c downstream;
    final z2 parent;
    private static final long serialVersionUID = 0x9908220FAAB56A59L;
    d upstream;

    public FlowableRefCount.RefCountSubscriber(c c0, z2 z20, FlowableRefCount.RefConnection flowableRefCount$RefConnection0) {
        super();
        this.downstream = c0;
        this.parent = z20;
        this.connection = flowableRefCount$RefConnection0;
    }

    @Override  // oe.d
    public void cancel() {
        SequentialDisposable sequentialDisposable0;
        this.upstream.cancel();
        if(this.compareAndSet(false, true)) {
            z2 z20 = this.parent;
            FlowableRefCount.RefConnection flowableRefCount$RefConnection0 = this.connection;
            __monitor_enter(z20);
            if(z20.h != null && z20.h == flowableRefCount$RefConnection0) {
                long v = flowableRefCount$RefConnection0.subscriberCount - 1L;
                flowableRefCount$RefConnection0.subscriberCount = v;
                if(v == 0L && flowableRefCount$RefConnection0.connected) {
                    try {
                        if(z20.e == 0L) {
                            z20.f(flowableRefCount$RefConnection0);
                            goto label_11;
                        }
                        goto label_13;
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(z20);
                        throw throwable0;
                    }
                label_11:
                    __monitor_exit(z20);
                    return;
                    try {
                    label_13:
                        sequentialDisposable0 = new SequentialDisposable();
                        flowableRefCount$RefConnection0.timer = sequentialDisposable0;
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(z20);
                        throw throwable0;
                    }
                    __monitor_exit(z20);
                    sequentialDisposable0.replace(z20.g.scheduleDirect(flowableRefCount$RefConnection0, z20.e, z20.f));
                    return;
                }
                __monitor_exit(z20);
                return;
            }
            __monitor_exit(z20);
        }
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.compareAndSet(false, true)) {
            this.parent.e(this.connection);
            this.downstream.onComplete();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.compareAndSet(false, true)) {
            this.parent.e(this.connection);
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.upstream.request(v);
    }
}

