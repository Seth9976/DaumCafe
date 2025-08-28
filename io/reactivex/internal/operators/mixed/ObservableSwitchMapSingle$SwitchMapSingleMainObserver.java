package io.reactivex.internal.operators.mixed;

import A7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.Q;
import v7.U;

final class ObservableSwitchMapSingle.SwitchMapSingleMainObserver extends AtomicInteger implements b, H {
    static final class SwitchMapSingleObserver extends AtomicReference implements Q {
        volatile Object item;
        final ObservableSwitchMapSingle.SwitchMapSingleMainObserver parent;
        private static final long serialVersionUID = 0x6F9E30E36197FFC7L;

        public SwitchMapSingleObserver(ObservableSwitchMapSingle.SwitchMapSingleMainObserver observableSwitchMapSingle$SwitchMapSingleMainObserver0) {
            super();
            this.parent = observableSwitchMapSingle$SwitchMapSingleMainObserver0;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // v7.Q
        public void onError(Throwable throwable0) {
            this.parent.innerError(this, throwable0);
        }

        @Override  // v7.Q
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }

        @Override  // v7.Q
        public void onSuccess(Object object0) {
            this.item = object0;
            this.parent.drain();
        }
    }

    static final SwitchMapSingleObserver INNER_DISPOSED = null;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final H downstream;
    final AtomicThrowable errors;
    final AtomicReference inner;
    final o mapper;
    private static final long serialVersionUID = 0xB50790B94F8997BEL;
    b upstream;

    static {
        ObservableSwitchMapSingle.SwitchMapSingleMainObserver.INNER_DISPOSED = new SwitchMapSingleObserver(null);
    }

    public ObservableSwitchMapSingle.SwitchMapSingleMainObserver(H h0, o o0, boolean z) {
        super();
        this.downstream = h0;
        this.mapper = o0;
        this.delayErrors = z;
        this.errors = new AtomicThrowable();
        this.inner = new AtomicReference();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.disposeInner();
    }

    public void disposeInner() {
        SwitchMapSingleObserver observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0 = (SwitchMapSingleObserver)this.inner.getAndSet(ObservableSwitchMapSingle.SwitchMapSingleMainObserver.INNER_DISPOSED);
        if(observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0 != null && observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0 != ObservableSwitchMapSingle.SwitchMapSingleMainObserver.INNER_DISPOSED) {
            observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0.dispose();
        }
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        H h0 = this.downstream;
        AtomicThrowable atomicThrowable0 = this.errors;
        AtomicReference atomicReference0 = this.inner;
        int v = 1;
        while(true) {
            if(this.cancelled) {
                return;
            }
            if(atomicThrowable0.get() != null && !this.delayErrors) {
                h0.onError(atomicThrowable0.terminate());
                return;
            }
            boolean z = this.done;
            SwitchMapSingleObserver observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0 = (SwitchMapSingleObserver)atomicReference0.get();
            if(z && observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0 == null) {
                Throwable throwable0 = atomicThrowable0.terminate();
                if(throwable0 != null) {
                    h0.onError(throwable0);
                    return;
                }
                h0.onComplete();
                return;
            }
            if(observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0 != null && observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0.item != null) {
                while(!atomicReference0.compareAndSet(observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0, null) && atomicReference0.get() == observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0) {
                }
                h0.onNext(observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0.item);
            }
            else {
                v = this.addAndGet(-v);
                if(v == 0) {
                    break;
                }
            }
        }
    }

    public void innerError(SwitchMapSingleObserver observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0, Throwable throwable0) {
        AtomicReference atomicReference0 = this.inner;
        do {
            if(atomicReference0.compareAndSet(observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0, null)) {
                if(!this.errors.addThrowable(throwable0)) {
                    break;
                }
                if(!this.delayErrors) {
                    this.upstream.dispose();
                    this.disposeInner();
                }
                this.drain();
                return;
            }
        }
        while(atomicReference0.get() == observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0);
        a.onError(throwable0);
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
            if(!this.delayErrors) {
                this.disposeInner();
            }
            this.done = true;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        U u0;
        SwitchMapSingleObserver observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0 = (SwitchMapSingleObserver)this.inner.get();
        if(observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0 != null) {
            observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0.dispose();
        }
        try {
            u0 = (U)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null SingleSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.upstream.dispose();
            this.inner.getAndSet(ObservableSwitchMapSingle.SwitchMapSingleMainObserver.INNER_DISPOSED);
            this.onError(throwable0);
            return;
        }
        SwitchMapSingleObserver observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver1 = new SwitchMapSingleObserver(this);
        SwitchMapSingleObserver observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver2;
        while((observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver2 = (SwitchMapSingleObserver)this.inner.get()) != ObservableSwitchMapSingle.SwitchMapSingleMainObserver.INNER_DISPOSED) {
            AtomicReference atomicReference0 = this.inner;
        label_15:
            if(atomicReference0.compareAndSet(observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver2, observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver1)) {
                u0.subscribe(observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver1);
                return;
            }
            if(atomicReference0.get() != observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver2) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_15;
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

