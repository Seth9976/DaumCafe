package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.j;
import v7.o;
import v7.q;
import v7.t;
import v7.w;

final class FlowableFlatMapMaybe.FlatMapMaybeSubscriber extends AtomicInteger implements d, o {
    final class InnerObserver extends AtomicReference implements b, t {
        private static final long serialVersionUID = 0xF90689EF97A3C632L;

        public InnerObserver(FlowableFlatMapMaybe.FlatMapMaybeSubscriber flowableFlatMapMaybe$FlatMapMaybeSubscriber0) {
            FlowableFlatMapMaybe.FlatMapMaybeSubscriber.this = flowableFlatMapMaybe$FlatMapMaybeSubscriber0;
            super();
        }

        @Override  // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((b)this.get()));
        }

        @Override  // v7.t
        public void onComplete() {
            FlowableFlatMapMaybe.FlatMapMaybeSubscriber.this.innerComplete(this);
        }

        @Override  // v7.t
        public void onError(Throwable throwable0) {
            FlowableFlatMapMaybe.FlatMapMaybeSubscriber.this.innerError(this, throwable0);
        }

        @Override  // v7.t
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }

        @Override  // v7.t
        public void onSuccess(Object object0) {
            FlowableFlatMapMaybe.FlatMapMaybeSubscriber.this.innerSuccess(this, object0);
        }
    }

    final AtomicInteger active;
    volatile boolean cancelled;
    final boolean delayErrors;
    final c downstream;
    final AtomicThrowable errors;
    final A7.o mapper;
    final int maxConcurrency;
    final AtomicReference queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x775A28D5B42D01B7L;
    final a set;
    d upstream;

    public FlowableFlatMapMaybe.FlatMapMaybeSubscriber(c c0, A7.o o0, boolean z, int v) {
        super();
        this.downstream = c0;
        this.mapper = o0;
        this.delayErrors = z;
        this.maxConcurrency = v;
        this.requested = new AtomicLong();
        this.set = new a();
        this.errors = new AtomicThrowable();
        this.active = new AtomicInteger(1);
        this.queue = new AtomicReference();
    }

    @Override  // oe.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        this.set.dispose();
    }

    public void clear() {
        io.reactivex.internal.queue.b b0 = (io.reactivex.internal.queue.b)this.queue.get();
        if(b0 != null) {
            b0.clear();
        }
    }

    public void drain() {
        if(this.getAndIncrement() == 0) {
            this.drainLoop();
        }
    }

    public void drainLoop() {
        boolean z;
        c c0 = this.downstream;
        AtomicInteger atomicInteger0 = this.active;
        AtomicReference atomicReference0 = this.queue;
        int v = 1;
        do {
            long v1 = this.requested.get();
            long v2;
            for(v2 = 0L; true; ++v2) {
                int v3 = Long.compare(v2, v1);
                z = false;
                if(v3 == 0) {
                    break;
                }
                if(this.cancelled) {
                    this.clear();
                    return;
                }
                if(!this.delayErrors && ((Throwable)this.errors.get()) != null) {
                    Throwable throwable0 = this.errors.terminate();
                    this.clear();
                    c0.onError(throwable0);
                    return;
                }
                boolean z1 = atomicInteger0.get() == 0;
                io.reactivex.internal.queue.b b0 = (io.reactivex.internal.queue.b)atomicReference0.get();
                Object object0 = b0 == null ? null : b0.poll();
                if(z1 && object0 == null) {
                    Throwable throwable1 = this.errors.terminate();
                    if(throwable1 != null) {
                        c0.onError(throwable1);
                        return;
                    }
                    c0.onComplete();
                    return;
                }
                if(object0 == null) {
                    break;
                }
                c0.onNext(object0);
            }
            if(v3 == 0) {
                if(this.cancelled) {
                    this.clear();
                    return;
                }
                if(!this.delayErrors && ((Throwable)this.errors.get()) != null) {
                    Throwable throwable2 = this.errors.terminate();
                    this.clear();
                    c0.onError(throwable2);
                    return;
                }
                boolean z2 = atomicInteger0.get() == 0;
                io.reactivex.internal.queue.b b1 = (io.reactivex.internal.queue.b)atomicReference0.get();
                if(b1 == null || b1.isEmpty()) {
                    z = true;
                }
                if(z2 && z) {
                    Throwable throwable3 = this.errors.terminate();
                    if(throwable3 != null) {
                        c0.onError(throwable3);
                        return;
                    }
                    c0.onComplete();
                    return;
                }
            }
            if(v2 != 0L) {
                io.reactivex.internal.util.c.produced(this.requested, v2);
                if(this.maxConcurrency != 0x7FFFFFFF) {
                    this.upstream.request(v2);
                }
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    public io.reactivex.internal.queue.b getOrCreateQueue() {
        while(true) {
            io.reactivex.internal.queue.b b0 = (io.reactivex.internal.queue.b)this.queue.get();
            if(b0 != null) {
                return b0;
            }
            io.reactivex.internal.queue.b b1 = new io.reactivex.internal.queue.b(j.bufferSize());
            AtomicReference atomicReference0 = this.queue;
            do {
                if(atomicReference0.compareAndSet(null, b1)) {
                    return b1;
                }
            }
            while(atomicReference0.get() == null);
        }
    }

    public void innerComplete(InnerObserver flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0) {
        boolean z = false;
        this.set.delete(flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0);
        if(this.get() == 0 && this.compareAndSet(0, 1)) {
            if(this.active.decrementAndGet() == 0) {
                z = true;
            }
            io.reactivex.internal.queue.b b0 = (io.reactivex.internal.queue.b)this.queue.get();
            if(z && (b0 == null || b0.isEmpty())) {
                Throwable throwable0 = this.errors.terminate();
                if(throwable0 != null) {
                    this.downstream.onError(throwable0);
                    return;
                }
                this.downstream.onComplete();
                return;
            }
            if(this.maxConcurrency != 0x7FFFFFFF) {
                this.upstream.request(1L);
            }
            if(this.decrementAndGet() == 0) {
                return;
            }
            this.drainLoop();
            return;
        }
        this.active.decrementAndGet();
        if(this.maxConcurrency != 0x7FFFFFFF) {
            this.upstream.request(1L);
        }
        this.drain();
    }

    public void innerError(InnerObserver flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0, Throwable throwable0) {
        this.set.delete(flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0);
        if(this.errors.addThrowable(throwable0)) {
            if(!this.delayErrors) {
                this.upstream.cancel();
                this.set.dispose();
            }
            else if(this.maxConcurrency != 0x7FFFFFFF) {
                this.upstream.request(1L);
            }
            this.active.decrementAndGet();
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    public void innerSuccess(InnerObserver flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0, Object object0) {
        boolean z = false;
        this.set.delete(flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0);
        if(this.get() != 0 || !this.compareAndSet(0, 1)) {
            io.reactivex.internal.queue.b b2 = this.getOrCreateQueue();
            __monitor_enter(b2);
            try {
                b2.offer(object0);
            }
            catch(Throwable throwable2) {
                __monitor_exit(b2);
                throw throwable2;
            }
            __monitor_exit(b2);
            this.active.decrementAndGet();
            if(this.getAndIncrement() != 0) {
                return;
            }
        }
        else {
            if(this.active.decrementAndGet() == 0) {
                z = true;
            }
            if(this.requested.get() == 0L) {
                io.reactivex.internal.queue.b b1 = this.getOrCreateQueue();
                __monitor_enter(b1);
                try {
                    b1.offer(object0);
                }
                catch(Throwable throwable1) {
                    __monitor_exit(b1);
                    throw throwable1;
                }
                __monitor_exit(b1);
            }
            else {
                this.downstream.onNext(object0);
                io.reactivex.internal.queue.b b0 = (io.reactivex.internal.queue.b)this.queue.get();
                if(z && (b0 == null || b0.isEmpty())) {
                    Throwable throwable0 = this.errors.terminate();
                    if(throwable0 != null) {
                        this.downstream.onError(throwable0);
                        return;
                    }
                    this.downstream.onComplete();
                    return;
                }
                io.reactivex.internal.util.c.produced(this.requested, 1L);
                if(this.maxConcurrency != 0x7FFFFFFF) {
                    this.upstream.request(1L);
                }
            }
            if(this.decrementAndGet() == 0) {
                return;
            }
        }
        this.drainLoop();
    }

    @Override  // v7.o
    public void onComplete() {
        this.active.decrementAndGet();
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.active.decrementAndGet();
        if(this.errors.addThrowable(throwable0)) {
            if(!this.delayErrors) {
                this.set.dispose();
            }
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        w w0;
        try {
            w0 = (w)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null MaybeSource");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.onError(throwable0);
            return;
        }
        this.active.getAndIncrement();
        InnerObserver flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0 = new InnerObserver(this);
        if(!this.cancelled && this.set.add(flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0)) {
            ((q)w0).subscribe(flowableFlatMapMaybe$FlatMapMaybeSubscriber$InnerObserver0);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            int v = this.maxConcurrency;
            if(v == 0x7FFFFFFF) {
                d0.request(0x7FFFFFFFFFFFFFFFL);
                return;
            }
            d0.request(((long)v));
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.drain();
        }
    }
}

