package io.reactivex.internal.operators.mixed;

import A7.o;
import C7.n;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.q;
import v7.t;
import v7.w;

final class ObservableConcatMapMaybe.ConcatMapMaybeMainObserver extends AtomicInteger implements b, H {
    static final class ConcatMapMaybeObserver extends AtomicReference implements t {
        final ObservableConcatMapMaybe.ConcatMapMaybeMainObserver parent;
        private static final long serialVersionUID = 0xD5A700F5220AE8BCL;

        public ConcatMapMaybeObserver(ObservableConcatMapMaybe.ConcatMapMaybeMainObserver observableConcatMapMaybe$ConcatMapMaybeMainObserver0) {
            super();
            this.parent = observableConcatMapMaybe$ConcatMapMaybeMainObserver0;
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
    volatile boolean done;
    final H downstream;
    final ErrorMode errorMode;
    final AtomicThrowable errors;
    final ConcatMapMaybeObserver inner;
    Object item;
    final o mapper;
    final n queue;
    private static final long serialVersionUID = -9140123220065488293L;
    volatile int state;
    b upstream;

    public ObservableConcatMapMaybe.ConcatMapMaybeMainObserver(H h0, o o0, int v, ErrorMode errorMode0) {
        super();
        this.downstream = h0;
        this.mapper = o0;
        this.errorMode = errorMode0;
        this.errors = new AtomicThrowable();
        this.inner = new ConcatMapMaybeObserver(this);
        this.queue = new io.reactivex.internal.queue.b(v);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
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
        H h0 = this.downstream;
        ErrorMode errorMode0 = this.errorMode;
        n n0 = this.queue;
        AtomicThrowable atomicThrowable0 = this.errors;
        int v = 1;
        while(true) {
            if(this.cancelled) {
                n0.clear();
                this.item = null;
            }
            else {
                boolean z = false;
                int v1 = this.state;
                if(atomicThrowable0.get() != null && (errorMode0 == ErrorMode.IMMEDIATE || errorMode0 == ErrorMode.BOUNDARY && v1 == 0)) {
                    n0.clear();
                    this.item = null;
                    h0.onError(atomicThrowable0.terminate());
                    return;
                }
                switch(v1) {
                    case 0: {
                        boolean z1 = this.done;
                        Object object0 = n0.poll();
                        if(object0 == null) {
                            z = true;
                        }
                        if(z1 && z) {
                            Throwable throwable0 = atomicThrowable0.terminate();
                            if(throwable0 == null) {
                                h0.onComplete();
                                return;
                            }
                            h0.onError(throwable0);
                            return;
                        }
                        if(!z) {
                            try {
                                w0 = (w)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null MaybeSource");
                            }
                            catch(Throwable throwable1) {
                                c.throwIfFatal(throwable1);
                                this.upstream.dispose();
                                n0.clear();
                                atomicThrowable0.addThrowable(throwable1);
                                h0.onError(atomicThrowable0.terminate());
                                return;
                            }
                            this.state = 1;
                            ((q)w0).subscribe(this.inner);
                        }
                        break;
                    }
                    case 2: {
                        goto label_46;
                    }
                }
            }
            v = this.addAndGet(-v);
            if(v == 0) {
                return;
            label_46:
                Object object1 = this.item;
                this.item = null;
                h0.onNext(object1);
                this.state = 0;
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
                this.upstream.dispose();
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

    @Override  // v7.H
    public void onNext(Object object0) {
        this.queue.offer(object0);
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

