package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.H;
import v7.M;

final class ObservableTakeLastTimed.TakeLastTimedObserver extends AtomicBoolean implements b, H {
    volatile boolean cancelled;
    final long count;
    final boolean delayError;
    final H downstream;
    Throwable error;
    final io.reactivex.internal.queue.b queue;
    final M scheduler;
    private static final long serialVersionUID = -5677354903406201275L;
    final long time;
    final TimeUnit unit;
    b upstream;

    public ObservableTakeLastTimed.TakeLastTimedObserver(H h0, long v, long v1, TimeUnit timeUnit0, M m0, int v2, boolean z) {
        super();
        this.downstream = h0;
        this.count = v;
        this.time = v1;
        this.unit = timeUnit0;
        this.scheduler = m0;
        this.queue = new io.reactivex.internal.queue.b(v2);
        this.delayError = z;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
            if(this.compareAndSet(false, true)) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        if(!this.compareAndSet(false, true)) {
            return;
        }
        H h0 = this.downstream;
        io.reactivex.internal.queue.b b0 = this.queue;
        boolean z = this.delayError;
        long v = this.scheduler.now(this.unit) - this.time;
        while(true) {
            if(this.cancelled) {
                b0.clear();
                return;
            }
            if(!z) {
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    b0.clear();
                    h0.onError(throwable0);
                    return;
                }
            }
            Object object0 = b0.poll();
            if(object0 == null) {
                Throwable throwable1 = this.error;
                if(throwable1 != null) {
                    h0.onError(throwable1);
                    return;
                }
                h0.onComplete();
                return;
            }
            Object object1 = b0.poll();
            if(((long)(((Long)object0))) >= v) {
                h0.onNext(object1);
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override  // v7.H
    public void onComplete() {
        this.drain();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        this.drain();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        io.reactivex.internal.queue.b b0 = this.queue;
        long v = this.scheduler.now(this.unit);
        long v1 = this.time;
        long v2 = this.count;
        boolean z = Long.compare(v2, 0x7FFFFFFFFFFFFFFFL) == 0;
        b0.offer(v, object0);
        while(!b0.isEmpty() && (((long)(((Long)b0.peek()))) <= v - v1 || !z && ((long)(b0.size() >> 1)) > v2)) {
            b0.poll();
            b0.poll();
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }
}

