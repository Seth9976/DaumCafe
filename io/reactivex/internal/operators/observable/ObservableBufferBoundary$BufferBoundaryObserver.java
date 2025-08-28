package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.A;
import v7.F;
import v7.H;

final class ObservableBufferBoundary.BufferBoundaryObserver extends AtomicInteger implements b, H {
    static final class BufferOpenObserver extends AtomicReference implements b, H {
        final ObservableBufferBoundary.BufferBoundaryObserver parent;
        private static final long serialVersionUID = 0x8A0EBA2505783C5AL;

        public BufferOpenObserver(ObservableBufferBoundary.BufferBoundaryObserver observableBufferBoundary$BufferBoundaryObserver0) {
            super();
            this.parent = observableBufferBoundary$BufferBoundaryObserver0;
        }

        @Override  // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.get() == DisposableHelper.DISPOSED;
        }

        @Override  // v7.H
        public void onComplete() {
            this.lazySet(DisposableHelper.DISPOSED);
            this.parent.openComplete(this);
        }

        @Override  // v7.H
        public void onError(Throwable throwable0) {
            this.lazySet(DisposableHelper.DISPOSED);
            this.parent.boundaryError(this, throwable0);
        }

        @Override  // v7.H
        public void onNext(Object object0) {
            this.parent.open(object0);
        }

        @Override  // v7.H
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }
    }

    final o bufferClose;
    final F bufferOpen;
    final Callable bufferSupplier;
    Map buffers;
    volatile boolean cancelled;
    volatile boolean done;
    final H downstream;
    final AtomicThrowable errors;
    long index;
    final a observers;
    final io.reactivex.internal.queue.b queue;
    private static final long serialVersionUID = 0x8A813D2E91500BFCL;
    final AtomicReference upstream;

    public ObservableBufferBoundary.BufferBoundaryObserver(H h0, F f0, o o0, Callable callable0) {
        super();
        this.downstream = h0;
        this.bufferSupplier = callable0;
        this.bufferOpen = f0;
        this.bufferClose = o0;
        this.queue = new io.reactivex.internal.queue.b(A.bufferSize());
        this.observers = new a();
        this.upstream = new AtomicReference();
        this.buffers = new LinkedHashMap();
        this.errors = new AtomicThrowable();
    }

    public void boundaryError(b b0, Throwable throwable0) {
        DisposableHelper.dispose(this.upstream);
        this.observers.delete(b0);
        this.onError(throwable0);
    }

    public void close(ObservableBufferBoundary.BufferCloseObserver observableBufferBoundary$BufferCloseObserver0, long v) {
        boolean z;
        this.observers.delete(observableBufferBoundary$BufferCloseObserver0);
        if(this.observers.size() == 0) {
            DisposableHelper.dispose(this.upstream);
            z = true;
        }
        else {
            z = false;
        }
        __monitor_enter(this);
        try {
            Map map0 = this.buffers;
            if(map0 != null) {
                Object object0 = map0.remove(v);
                this.queue.offer(object0);
                goto label_15;
            }
            goto label_20;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_15:
        __monitor_exit(this);
        if(z) {
            this.done = true;
        }
        this.drain();
        return;
    label_20:
        __monitor_exit(this);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(DisposableHelper.dispose(this.upstream)) {
            this.cancelled = true;
            this.observers.dispose();
            __monitor_enter(this);
            this.buffers = null;
            __monitor_exit(this);
            if(this.getAndIncrement() != 0) {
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
        int v = 1;
        while(true) {
            if(this.cancelled) {
                b0.clear();
                return;
            }
            boolean z = this.done;
            if(z && this.errors.get() != null) {
                b0.clear();
                h0.onError(this.errors.terminate());
                return;
            }
            Collection collection0 = (Collection)b0.poll();
            if(z && collection0 == null) {
                h0.onComplete();
                return;
            }
            if(collection0 == null) {
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            h0.onNext(collection0);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.upstream.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        this.observers.dispose();
        __monitor_enter(this);
        try {
            Map map0 = this.buffers;
            if(map0 != null) {
                for(Object object0: map0.values()) {
                    this.queue.offer(((Collection)object0));
                }
                this.buffers = null;
                goto label_14;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_14:
        __monitor_exit(this);
        this.done = true;
        this.drain();
        return;
    label_18:
        __monitor_exit(this);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            this.observers.dispose();
            __monitor_enter(this);
            this.buffers = null;
            __monitor_exit(this);
            this.done = true;
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        __monitor_enter(this);
        try {
            Map map0 = this.buffers;
            if(map0 != null) {
                Iterator iterator0 = map0.values().iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_11;
                    }
                    Object object1 = iterator0.next();
                    ((Collection)object1).add(object0);
                }
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_11:
        __monitor_exit(this);
        return;
    label_13:
        __monitor_exit(this);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this.upstream, b0)) {
            BufferOpenObserver observableBufferBoundary$BufferBoundaryObserver$BufferOpenObserver0 = new BufferOpenObserver(this);
            this.observers.add(observableBufferBoundary$BufferBoundaryObserver$BufferOpenObserver0);
            this.bufferOpen.subscribe(observableBufferBoundary$BufferBoundaryObserver$BufferOpenObserver0);
        }
    }

    public void open(Object object0) {
        F f0;
        Collection collection0;
        try {
            collection0 = (Collection)N.requireNonNull(this.bufferSupplier.call(), "The bufferSupplier returned a null Collection");
            f0 = (F)N.requireNonNull(this.bufferClose.apply(object0), "The bufferClose returned a null ObservableSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            DisposableHelper.dispose(this.upstream);
            this.onError(throwable0);
            return;
        }
        long v = this.index;
        this.index = v + 1L;
        __monitor_enter(this);
        try {
            Map map0 = this.buffers;
            if(map0 != null) {
                map0.put(v, collection0);
                goto label_18;
            }
            goto label_23;
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
    label_18:
        __monitor_exit(this);
        ObservableBufferBoundary.BufferCloseObserver observableBufferBoundary$BufferCloseObserver0 = new ObservableBufferBoundary.BufferCloseObserver(this, v);
        this.observers.add(observableBufferBoundary$BufferCloseObserver0);
        f0.subscribe(observableBufferBoundary$BufferCloseObserver0);
        return;
    label_23:
        __monitor_exit(this);
    }

    public void openComplete(BufferOpenObserver observableBufferBoundary$BufferBoundaryObserver$BufferOpenObserver0) {
        this.observers.delete(observableBufferBoundary$BufferBoundaryObserver$BufferOpenObserver0);
        if(this.observers.size() == 0) {
            DisposableHelper.dispose(this.upstream);
            this.done = true;
            this.drain();
        }
    }
}

