package io.reactivex.internal.operators.mixed;

import C7.n;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;
import v7.q;
import v7.t;
import v7.w;

final class FlowableConcatMapMaybe.ConcatMapMaybeSubscriber extends AtomicInteger implements d, o {
    static final class ConcatMapMaybeObserver extends AtomicReference implements t {
        final FlowableConcatMapMaybe.ConcatMapMaybeSubscriber parent;
        private static final long serialVersionUID = 0xD5A700F5220AE8BCL;

        public ConcatMapMaybeObserver(FlowableConcatMapMaybe.ConcatMapMaybeSubscriber flowableConcatMapMaybe$ConcatMapMaybeSubscriber0) {
            super();
            this.parent = flowableConcatMapMaybe$ConcatMapMaybeSubscriber0;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // v7.t
        public void onComplete() {
            this.parent.innerComplete();
        }

        @Override  // v7.t
        public void onError(Throwable throwable0) {
            this.parent.innerError(throwable0);
        }

        @Override  // v7.t
        public void onSubscribe(b b0) {
            DisposableHelper.replace(this, b0);
        }

        @Override  // v7.t
        public void onSuccess(Object object0) {
            this.parent.innerSuccess(object0);
        }
    }

    static final int STATE_ACTIVE = 1;
    static final int STATE_INACTIVE = 0;
    static final int STATE_RESULT_VALUE = 2;
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    final c downstream;
    long emitted;
    final ErrorMode errorMode;
    final AtomicThrowable errors;
    final ConcatMapMaybeObserver inner;
    Object item;
    final A7.o mapper;
    final int prefetch;
    final n queue;
    final AtomicLong requested;
    private static final long serialVersionUID = -9140123220065488293L;
    volatile int state;
    d upstream;

    public FlowableConcatMapMaybe.ConcatMapMaybeSubscriber(c c0, A7.o o0, int v, ErrorMode errorMode0) {
        super();
        this.downstream = c0;
        this.mapper = o0;
        this.prefetch = v;
        this.errorMode = errorMode0;
        this.requested = new AtomicLong();
        this.errors = new AtomicThrowable();
        this.inner = new ConcatMapMaybeObserver(this);
        this.queue = new SpscArrayQueue(v);
    }

    @Override  // oe.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        this.inner.dispose();
        if(this.getAndIncrement() == 0) {
            this.queue.clear();
            this.item = null;
        }
    }

    public void drain() {
        w w0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        ErrorMode errorMode0 = this.errorMode;
        n n0 = this.queue;
        AtomicThrowable atomicThrowable0 = this.errors;
        AtomicLong atomicLong0 = this.requested;
        int v = this.prefetch - (this.prefetch >> 1);
        int v1 = 1;
        while(true) {
            if(this.cancelled) {
                n0.clear();
                this.item = null;
            }
            else {
                int v2 = this.state;
                if(atomicThrowable0.get() != null && (errorMode0 == ErrorMode.IMMEDIATE || errorMode0 == ErrorMode.BOUNDARY && v2 == 0)) {
                    n0.clear();
                    this.item = null;
                    c0.onError(atomicThrowable0.terminate());
                    return;
                }
                switch(v2) {
                    case 0: {
                        boolean z = this.done;
                        Object object0 = n0.poll();
                        if(z && object0 == null) {
                            Throwable throwable0 = atomicThrowable0.terminate();
                            if(throwable0 == null) {
                                c0.onComplete();
                                return;
                            }
                            c0.onError(throwable0);
                            return;
                        }
                        if(object0 != null) {
                            int v3 = this.consumed + 1;
                            if(v3 == v) {
                                this.consumed = 0;
                                this.upstream.request(((long)v));
                            }
                            else {
                                this.consumed = v3;
                            }
                            try {
                                w0 = (w)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null MaybeSource");
                            }
                            catch(Throwable throwable1) {
                                io.reactivex.exceptions.c.throwIfFatal(throwable1);
                                this.upstream.cancel();
                                n0.clear();
                                atomicThrowable0.addThrowable(throwable1);
                                c0.onError(atomicThrowable0.terminate());
                                return;
                            }
                            this.state = 1;
                            ((q)w0).subscribe(this.inner);
                        }
                        break;
                    }
                    case 2: {
                        long v4 = this.emitted;
                        if(v4 != atomicLong0.get()) {
                            Object object1 = this.item;
                            this.item = null;
                            c0.onNext(object1);
                            this.emitted = v4 + 1L;
                            this.state = 0;
                            continue;
                        }
                    }
                }
            }
            v1 = this.addAndGet(-v1);
            if(v1 == 0) {
                break;
            }
        }
    }

    public void innerComplete() {
        this.state = 0;
        this.drain();
    }

    public void innerError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            if(this.errorMode != ErrorMode.END) {
                this.upstream.cancel();
            }
            this.state = 0;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    public void innerSuccess(Object object0) {
        this.item = object0;
        this.state = 2;
        this.drain();
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            if(this.errorMode == ErrorMode.IMMEDIATE) {
                this.inner.dispose();
            }
            this.done = true;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(!this.queue.offer(object0)) {
            this.upstream.cancel();
            this.onError(new MissingBackpressureException("queue full?!"));
            return;
        }
        this.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(((long)this.prefetch));
        }
    }

    @Override  // oe.d
    public void request(long v) {
        io.reactivex.internal.util.c.add(this.requested, v);
        this.drain();
    }
}

