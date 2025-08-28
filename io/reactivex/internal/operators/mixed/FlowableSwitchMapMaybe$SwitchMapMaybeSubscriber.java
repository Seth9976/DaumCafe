package io.reactivex.internal.operators.mixed;

import F7.a;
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
import v7.o;
import v7.q;
import v7.t;
import v7.w;

final class FlowableSwitchMapMaybe.SwitchMapMaybeSubscriber extends AtomicInteger implements d, o {
    static final class SwitchMapMaybeObserver extends AtomicReference implements t {
        volatile Object item;
        final FlowableSwitchMapMaybe.SwitchMapMaybeSubscriber parent;
        private static final long serialVersionUID = 0x6F9E30E36197FFC7L;

        public SwitchMapMaybeObserver(FlowableSwitchMapMaybe.SwitchMapMaybeSubscriber flowableSwitchMapMaybe$SwitchMapMaybeSubscriber0) {
            super();
            this.parent = flowableSwitchMapMaybe$SwitchMapMaybeSubscriber0;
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
    final c downstream;
    long emitted;
    final AtomicThrowable errors;
    final AtomicReference inner;
    final A7.o mapper;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xB50790B94F8997BEL;
    d upstream;

    static {
        FlowableSwitchMapMaybe.SwitchMapMaybeSubscriber.INNER_DISPOSED = new SwitchMapMaybeObserver(null);
    }

    public FlowableSwitchMapMaybe.SwitchMapMaybeSubscriber(c c0, A7.o o0, boolean z) {
        super();
        this.downstream = c0;
        this.mapper = o0;
        this.delayErrors = z;
        this.errors = new AtomicThrowable();
        this.requested = new AtomicLong();
        this.inner = new AtomicReference();
    }

    @Override  // oe.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        this.disposeInner();
    }

    public void disposeInner() {
        SwitchMapMaybeObserver flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0 = (SwitchMapMaybeObserver)this.inner.getAndSet(FlowableSwitchMapMaybe.SwitchMapMaybeSubscriber.INNER_DISPOSED);
        if(flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0 != null && flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0 != FlowableSwitchMapMaybe.SwitchMapMaybeSubscriber.INNER_DISPOSED) {
            flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0.dispose();
        }
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        AtomicThrowable atomicThrowable0 = this.errors;
        AtomicReference atomicReference0 = this.inner;
        AtomicLong atomicLong0 = this.requested;
        long v = this.emitted;
        int v1 = 1;
        while(true) {
            if(this.cancelled) {
                return;
            }
            if(atomicThrowable0.get() != null && !this.delayErrors) {
                c0.onError(atomicThrowable0.terminate());
                return;
            }
            boolean z = this.done;
            SwitchMapMaybeObserver flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0 = (SwitchMapMaybeObserver)atomicReference0.get();
            if(z && flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0 == null) {
                Throwable throwable0 = atomicThrowable0.terminate();
                if(throwable0 != null) {
                    c0.onError(throwable0);
                    return;
                }
                c0.onComplete();
                return;
            }
            if(flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0 != null && flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0.item != null && v != atomicLong0.get()) {
                while(!atomicReference0.compareAndSet(flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0, null) && atomicReference0.get() == flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0) {
                }
                c0.onNext(flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0.item);
                ++v;
            }
            else {
                this.emitted = v;
                v1 = this.addAndGet(-v1);
                if(v1 == 0) {
                    break;
                }
            }
        }
    }

    public void innerComplete(SwitchMapMaybeObserver flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0) {
        AtomicReference atomicReference0 = this.inner;
        do {
            if(atomicReference0.compareAndSet(flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0, null)) {
                this.drain();
                return;
            }
        }
        while(atomicReference0.get() == flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0);
    }

    public void innerError(SwitchMapMaybeObserver flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0, Throwable throwable0) {
        AtomicReference atomicReference0 = this.inner;
        do {
            if(atomicReference0.compareAndSet(flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0, null)) {
                if(!this.errors.addThrowable(throwable0)) {
                    break;
                }
                if(!this.delayErrors) {
                    this.upstream.cancel();
                    this.disposeInner();
                }
                this.drain();
                return;
            }
        }
        while(atomicReference0.get() == flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0);
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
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

    @Override  // v7.o
    public void onNext(Object object0) {
        w w0;
        SwitchMapMaybeObserver flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0 = (SwitchMapMaybeObserver)this.inner.get();
        if(flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0 != null) {
            flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0.dispose();
        }
        try {
            w0 = (w)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null MaybeSource");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.inner.getAndSet(FlowableSwitchMapMaybe.SwitchMapMaybeSubscriber.INNER_DISPOSED);
            this.onError(throwable0);
            return;
        }
        SwitchMapMaybeObserver flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver1 = new SwitchMapMaybeObserver(this);
        SwitchMapMaybeObserver flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver2;
        while((flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver2 = (SwitchMapMaybeObserver)this.inner.get()) != FlowableSwitchMapMaybe.SwitchMapMaybeSubscriber.INNER_DISPOSED) {
            AtomicReference atomicReference0 = this.inner;
        label_15:
            if(atomicReference0.compareAndSet(flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver2, flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver1)) {
                ((q)w0).subscribe(flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver1);
                return;
            }
            if(atomicReference0.get() != flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver2) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_15;
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        io.reactivex.internal.util.c.add(this.requested, v);
        this.drain();
    }
}

