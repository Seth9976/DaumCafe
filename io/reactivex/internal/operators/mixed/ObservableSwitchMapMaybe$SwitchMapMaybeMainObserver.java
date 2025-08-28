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
import v7.q;
import v7.t;
import v7.w;

final class ObservableSwitchMapMaybe.SwitchMapMaybeMainObserver extends AtomicInteger implements b, H {
    static final class SwitchMapMaybeObserver extends AtomicReference implements t {
        volatile Object item;
        final ObservableSwitchMapMaybe.SwitchMapMaybeMainObserver parent;
        private static final long serialVersionUID = 0x6F9E30E36197FFC7L;

        public SwitchMapMaybeObserver(ObservableSwitchMapMaybe.SwitchMapMaybeMainObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver0) {
            super();
            this.parent = observableSwitchMapMaybe$SwitchMapMaybeMainObserver0;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // v7.t
        public void onComplete() {
            this.parent.innerComplete(this);
        }

        @Override  // v7.t
        public void onError(Throwable throwable0) {
            this.parent.innerError(this, throwable0);
        }

        @Override  // v7.t
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }

        @Override  // v7.t
        public void onSuccess(Object object0) {
            this.item = object0;
            this.parent.drain();
        }
    }

    static final SwitchMapMaybeObserver INNER_DISPOSED = null;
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
        ObservableSwitchMapMaybe.SwitchMapMaybeMainObserver.INNER_DISPOSED = new SwitchMapMaybeObserver(null);
    }

    public ObservableSwitchMapMaybe.SwitchMapMaybeMainObserver(H h0, o o0, boolean z) {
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
        SwitchMapMaybeObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 = (SwitchMapMaybeObserver)this.inner.getAndSet(ObservableSwitchMapMaybe.SwitchMapMaybeMainObserver.INNER_DISPOSED);
        if(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 != null && observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 != ObservableSwitchMapMaybe.SwitchMapMaybeMainObserver.INNER_DISPOSED) {
            observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0.dispose();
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
            SwitchMapMaybeObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 = (SwitchMapMaybeObserver)atomicReference0.get();
            if(z && observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 == null) {
                Throwable throwable0 = atomicThrowable0.terminate();
                if(throwable0 != null) {
                    h0.onError(throwable0);
                    return;
                }
                h0.onComplete();
                return;
            }
            if(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 != null && observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0.item != null) {
                while(!atomicReference0.compareAndSet(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0, null) && atomicReference0.get() == observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0) {
                }
                h0.onNext(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0.item);
            }
            else {
                v = this.addAndGet(-v);
                if(v == 0) {
                    break;
                }
            }
        }
    }

    public void innerComplete(SwitchMapMaybeObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0) {
        AtomicReference atomicReference0 = this.inner;
        do {
            if(atomicReference0.compareAndSet(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0, null)) {
                this.drain();
                return;
            }
        }
        while(atomicReference0.get() == observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0);
    }

    public void innerError(SwitchMapMaybeObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0, Throwable throwable0) {
        AtomicReference atomicReference0 = this.inner;
        do {
            if(atomicReference0.compareAndSet(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0, null)) {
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
        while(atomicReference0.get() == observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0);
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
        w w0;
        SwitchMapMaybeObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 = (SwitchMapMaybeObserver)this.inner.get();
        if(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 != null) {
            observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0.dispose();
        }
        try {
            w0 = (w)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null MaybeSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.upstream.dispose();
            this.inner.getAndSet(ObservableSwitchMapMaybe.SwitchMapMaybeMainObserver.INNER_DISPOSED);
            this.onError(throwable0);
            return;
        }
        SwitchMapMaybeObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver1 = new SwitchMapMaybeObserver(this);
        SwitchMapMaybeObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver2;
        while((observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver2 = (SwitchMapMaybeObserver)this.inner.get()) != ObservableSwitchMapMaybe.SwitchMapMaybeMainObserver.INNER_DISPOSED) {
            AtomicReference atomicReference0 = this.inner;
        label_15:
            if(atomicReference0.compareAndSet(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver2, observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver1)) {
                ((q)w0).subscribe(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver1);
                return;
            }
            if(atomicReference0.get() != observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver2) {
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

