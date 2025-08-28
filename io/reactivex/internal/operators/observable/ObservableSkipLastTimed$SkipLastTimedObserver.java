package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import v7.H;
import v7.M;

final class ObservableSkipLastTimed.SkipLastTimedObserver extends AtomicInteger implements b, H {
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    final H downstream;
    Throwable error;
    final io.reactivex.internal.queue.b queue;
    final M scheduler;
    private static final long serialVersionUID = -5677354903406201275L;
    final long time;
    final TimeUnit unit;
    b upstream;

    public ObservableSkipLastTimed.SkipLastTimedObserver(H h0, long v, TimeUnit timeUnit0, M m0, int v1, boolean z) {
        super();
        this.downstream = h0;
        this.time = v;
        this.unit = timeUnit0;
        this.scheduler = m0;
        this.queue = new io.reactivex.internal.queue.b(v1);
        this.delayError = z;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        H h0 = this.downstream;
        io.reactivex.internal.queue.b b0 = this.queue;
        boolean z = this.delayError;
        TimeUnit timeUnit0 = this.unit;
        M m0 = this.scheduler;
        long v = this.time;
        int v1 = 1;
        while(true) {
            if(this.cancelled) {
                this.queue.clear();
                return;
            }
            boolean z1 = this.done;
            Long long0 = (Long)b0.peek();
            boolean z2 = long0 == null || ((long)long0) <= m0.now(timeUnit0) - v ? long0 == null : true;
            if(z1) {
                if(!z) {
                    Throwable throwable1 = this.error;
                    if(throwable1 != null) {
                        this.queue.clear();
                        h0.onError(throwable1);
                        return;
                    }
                    if(z2) {
                        h0.onComplete();
                        return;
                    }
                }
                else if(z2) {
                    Throwable throwable0 = this.error;
                    if(throwable0 != null) {
                        h0.onError(throwable0);
                        return;
                    }
                    h0.onComplete();
                    return;
                }
            }
            if(z2) {
                v1 = this.addAndGet(-v1);
                if(v1 != 0) {
                    continue;
                }
                return;
            }
            b0.poll();
            h0.onNext(b0.poll());
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override  // v7.H
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        this.done = true;
        this.drain();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        Long long0 = this.scheduler.now(this.unit);
        this.queue.offer(long0, object0);
        this.drain();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }
}

