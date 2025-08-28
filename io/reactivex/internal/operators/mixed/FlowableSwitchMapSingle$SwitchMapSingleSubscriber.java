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
import v7.Q;
import v7.U;
import v7.o;

final class FlowableSwitchMapSingle.SwitchMapSingleSubscriber extends AtomicInteger implements d, o {
    static final class SwitchMapSingleObserver extends AtomicReference implements Q {
        volatile Object item;
        final FlowableSwitchMapSingle.SwitchMapSingleSubscriber parent;
        private static final long serialVersionUID = 0x6F9E30E36197FFC7L;

        public SwitchMapSingleObserver(FlowableSwitchMapSingle.SwitchMapSingleSubscriber flowableSwitchMapSingle$SwitchMapSingleSubscriber0) {
            super();
            this.parent = flowableSwitchMapSingle$SwitchMapSingleSubscriber0;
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
    final c downstream;
    long emitted;
    final AtomicThrowable errors;
    final AtomicReference inner;
    final A7.o mapper;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xB50790B94F8997BEL;
    d upstream;

    static {
        FlowableSwitchMapSingle.SwitchMapSingleSubscriber.INNER_DISPOSED = new SwitchMapSingleObserver(null);
    }

    public FlowableSwitchMapSingle.SwitchMapSingleSubscriber(c c0, A7.o o0, boolean z) {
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
        SwitchMapSingleObserver flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0 = (SwitchMapSingleObserver)this.inner.getAndSet(FlowableSwitchMapSingle.SwitchMapSingleSubscriber.INNER_DISPOSED);
        if(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0 != null && flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0 != FlowableSwitchMapSingle.SwitchMapSingleSubscriber.INNER_DISPOSED) {
            flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0.dispose();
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
            SwitchMapSingleObserver flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0 = (SwitchMapSingleObserver)atomicReference0.get();
            if(z && flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0 == null) {
                Throwable throwable0 = atomicThrowable0.terminate();
                if(throwable0 != null) {
                    c0.onError(throwable0);
                    return;
                }
                c0.onComplete();
                return;
            }
            if(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0 != null && flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0.item != null && v != atomicLong0.get()) {
                while(!atomicReference0.compareAndSet(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0, null) && atomicReference0.get() == flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0) {
                }
                c0.onNext(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0.item);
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

    public void innerError(SwitchMapSingleObserver flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0, Throwable throwable0) {
        AtomicReference atomicReference0 = this.inner;
        do {
            if(atomicReference0.compareAndSet(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0, null)) {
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
        while(atomicReference0.get() == flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0);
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
        U u0;
        SwitchMapSingleObserver flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0 = (SwitchMapSingleObserver)this.inner.get();
        if(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0 != null) {
            flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0.dispose();
        }
        try {
            u0 = (U)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null SingleSource");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.inner.getAndSet(FlowableSwitchMapSingle.SwitchMapSingleSubscriber.INNER_DISPOSED);
            this.onError(throwable0);
            return;
        }
        SwitchMapSingleObserver flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver1 = new SwitchMapSingleObserver(this);
        SwitchMapSingleObserver flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver2;
        while((flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver2 = (SwitchMapSingleObserver)this.inner.get()) != FlowableSwitchMapSingle.SwitchMapSingleSubscriber.INNER_DISPOSED) {
            AtomicReference atomicReference0 = this.inner;
        label_15:
            if(atomicReference0.compareAndSet(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver2, flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver1)) {
                u0.subscribe(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver1);
                return;
            }
            if(atomicReference0.get() != flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver2) {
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

