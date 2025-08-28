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

final class FlowableInterval.IntervalSubscriber extends AtomicLong implements Runnable, d {
    long count;
    final c downstream;
    final AtomicReference resource;
    private static final long serialVersionUID = 0xD902BD31A5E97959L;

    public FlowableInterval.IntervalSubscriber(c c0) {
        super();
        this.resource = new AtomicReference();
        this.downstream = c0;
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
        if(this.resource.get() != DisposableHelper.DISPOSED) {
            if(this.get() != 0L) {
                long v = this.count;
                this.count = v + 1L;
                this.downstream.onNext(v);
                io.reactivex.internal.util.c.produced(this, 1L);
                return;
            }
            StringBuilder stringBuilder0 = new StringBuilder("Can\'t deliver value ");
            MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException(e.n(this.count, " due to lack of requests", stringBuilder0));
            this.downstream.onError(missingBackpressureException0);
            DisposableHelper.dispose(this.resource);
        }
    }

    public void setResource(b b0) {
        DisposableHelper.setOnce(this.resource, b0);
    }
}

