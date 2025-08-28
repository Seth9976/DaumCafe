package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.A;
import v7.H;
import v7.q;
import v7.t;
import v7.w;

final class ObservableFlatMapMaybe.FlatMapMaybeObserver extends AtomicInteger implements b, H {
    final class InnerObserver extends AtomicReference implements b, t {
        private static final long serialVersionUID = 0xF90689EF97A3C632L;

        public InnerObserver(ObservableFlatMapMaybe.FlatMapMaybeObserver observableFlatMapMaybe$FlatMapMaybeObserver0) {
            ObservableFlatMapMaybe.FlatMapMaybeObserver.this = observableFlatMapMaybe$FlatMapMaybeObserver0;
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
            ObservableFlatMapMaybe.FlatMapMaybeObserver.this.innerComplete(this);
        }

        @Override  // v7.t
        public void onError(Throwable throwable0) {
            ObservableFlatMapMaybe.FlatMapMaybeObserver.this.innerError(this, throwable0);
        }

        @Override  // v7.t
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }

        @Override  // v7.t
        public void onSuccess(Object object0) {
            ObservableFlatMapMaybe.FlatMapMaybeObserver.this.innerSuccess(this, object0);
        }
    }

    final AtomicInteger active;
    volatile boolean cancelled;
    final boolean delayErrors;
    final H downstream;
    final AtomicThrowable errors;
    final o mapper;
    final AtomicReference queue;
    private static final long serialVersionUID = 0x775A28D5B42D01B7L;
    final a set;
    b upstream;

    public ObservableFlatMapMaybe.FlatMapMaybeObserver(H h0, o o0, boolean z) {
        super();
        this.downstream = h0;
        this.mapper = o0;
        this.delayErrors = z;
        this.set = new a();
        this.errors = new AtomicThrowable();
        this.active = new AtomicInteger(1);
        this.queue = new AtomicReference();
    }

    public void clear() {
        io.reactivex.internal.queue.b b0 = (io.reactivex.internal.queue.b)this.queue.get();
        if(b0 != null) {
            b0.clear();
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.set.dispose();
    }

    public void drain() {
        if(this.getAndIncrement() == 0) {
            this.drainLoop();
        }
    }

    public void drainLoop() {
        H h0 = this.downstream;
        AtomicInteger atomicInteger0 = this.active;
        AtomicReference atomicReference0 = this.queue;
        int v = 1;
        while(true) {
            boolean z = false;
            if(this.cancelled) {
                this.clear();
                return;
            }
            if(!this.delayErrors && ((Throwable)this.errors.get()) != null) {
                Throwable throwable0 = this.errors.terminate();
                this.clear();
                h0.onError(throwable0);
                return;
            }
            boolean z1 = atomicInteger0.get() == 0;
            io.reactivex.internal.queue.b b0 = (io.reactivex.internal.queue.b)atomicReference0.get();
            Object object0 = b0 == null ? null : b0.poll();
            if(object0 == null) {
                z = true;
            }
            if(z1 && z) {
                Throwable throwable1 = this.errors.terminate();
                if(throwable1 != null) {
                    h0.onError(throwable1);
                    return;
                }
                h0.onComplete();
                return;
            }
            if(z) {
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            h0.onNext(object0);
        }
    }

    public io.reactivex.internal.queue.b getOrCreateQueue() {
        while(true) {
            io.reactivex.internal.queue.b b0 = (io.reactivex.internal.queue.b)this.queue.get();
            if(b0 != null) {
                return b0;
            }
            io.reactivex.internal.queue.b b1 = new io.reactivex.internal.queue.b(A.bufferSize());
            AtomicReference atomicReference0 = this.queue;
            do {
                if(atomicReference0.compareAndSet(null, b1)) {
                    return b1;
                }
            }
            while(atomicReference0.get() == null);
        }
    }

    public void innerComplete(InnerObserver observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0) {
        boolean z = false;
        this.set.delete(observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0);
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
            if(this.decrementAndGet() == 0) {
                return;
            }
            this.drainLoop();
            return;
        }
        this.active.decrementAndGet();
        this.drain();
    }

    public void innerError(InnerObserver observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0, Throwable throwable0) {
        this.set.delete(observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0);
        if(this.errors.addThrowable(throwable0)) {
            if(!this.delayErrors) {
                this.upstream.dispose();
                this.set.dispose();
            }
            this.active.decrementAndGet();
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    public void innerSuccess(InnerObserver observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0, Object object0) {
        boolean z = false;
        this.set.delete(observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0);
        if(this.get() != 0 || !this.compareAndSet(0, 1)) {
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
            this.active.decrementAndGet();
            if(this.getAndIncrement() != 0) {
                return;
            }
        }
        else {
            this.downstream.onNext(object0);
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
            if(this.decrementAndGet() == 0) {
                return;
            }
        }
        this.drainLoop();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override  // v7.H
    public void onComplete() {
        this.active.decrementAndGet();
        this.drain();
    }

    @Override  // v7.H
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

    @Override  // v7.H
    public void onNext(Object object0) {
        w w0;
        try {
            w0 = (w)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null MaybeSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.upstream.dispose();
            this.onError(throwable0);
            return;
        }
        this.active.getAndIncrement();
        InnerObserver observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0 = new InnerObserver(this);
        if(!this.cancelled && this.set.add(observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0)) {
            ((q)w0).subscribe(observableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver0);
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

