package io.reactivex.internal.operators.flowable;

import B.e;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;

final class FlowableIntervalRange.IntervalRangeSubscriber extends AtomicLong implements Runnable, d {
    long count;
    final c downstream;
    final long end;
    final AtomicReference resource;
    private static final long serialVersionUID = 0xD902BD31A5E97959L;

    public FlowableIntervalRange.IntervalRangeSubscriber(c c0, long v, long v1) {
        super();
        this.resource = new AtomicReference();
        this.downstream = c0;
        this.count = v;
        this.end = v1;
    }

    @Override  // oe.d
    public void cancel() {
        DisposableHelper.dispose(this.resource);
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this, v);
        }
    }

    @Override
    public void run() {
        Object object0 = this.resource.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(object0 != disposableHelper0) {
            long v = this.get();
            if(v == 0L) {
                StringBuilder stringBuilder0 = new StringBuilder("Can\'t deliver value ");
                MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException(e.n(this.count, " due to lack of requests", stringBuilder0));
                this.downstream.onError(missingBackpressureException0);
                DisposableHelper.dispose(this.resource);
            }
            else {
                long v1 = this.count;
                this.downstream.onNext(v1);
                if(v1 == this.end) {
                    if(this.resource.get() != disposableHelper0) {
                        this.downstream.onComplete();
                    }
                    DisposableHelper.dispose(this.resource);
                    return;
                }
                this.count = v1 + 1L;
                if(v != 0x7FFFFFFFFFFFFFFFL) {
                    this.decrementAndGet();
                }
            }
        }
    }

    public void setResource(b b0) {
        DisposableHelper.setOnce(this.resource, b0);
    }
}

