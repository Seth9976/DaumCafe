package io.reactivex.internal.operators.observable;

import C7.j;
import C7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import v7.H;
import v7.L;

final class ObservableObserveOn.ObserveOnObserver extends BasicIntQueueDisposable implements Runnable, H {
    final int bufferSize;
    final boolean delayError;
    volatile boolean disposed;
    volatile boolean done;
    final H downstream;
    Throwable error;
    boolean outputFused;
    o queue;
    private static final long serialVersionUID = 0x5B45D4A143741CA0L;
    int sourceMode;
    b upstream;
    final L worker;

    public ObservableObserveOn.ObserveOnObserver(H h0, L l0, boolean z, int v) {
        super();
        this.downstream = h0;
        this.worker = l0;
        this.delayError = z;
        this.bufferSize = v;
    }

    public boolean checkTerminated(boolean z, boolean z1, H h0) {
        if(this.disposed) {
            this.queue.clear();
            return true;
        }
        if(z) {
            Throwable throwable0 = this.error;
            if(!this.delayError) {
                if(throwable0 != null) {
                    this.disposed = true;
                    this.queue.clear();
                    h0.onError(throwable0);
                    this.worker.dispose();
                    return true;
                }
                if(z1) {
                    this.disposed = true;
                    h0.onComplete();
                    this.worker.dispose();
                    return true;
                }
            }
            else if(z1) {
                this.disposed = true;
                if(throwable0 == null) {
                    h0.onComplete();
                }
                else {
                    h0.onError(throwable0);
                }
                this.worker.dispose();
                return true;
            }
        }
        return false;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void clear() {
        this.queue.clear();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void dispose() {
        if(!this.disposed) {
            this.disposed = true;
            this.upstream.dispose();
            this.worker.dispose();
            if(!this.outputFused && this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void drainFused() {
        int v = 1;
        do {
            if(this.disposed) {
                return;
            }
            boolean z = this.done;
            if(!this.delayError && z && this.error != null) {
                this.disposed = true;
                this.downstream.onError(this.error);
                this.worker.dispose();
                return;
            }
            this.downstream.onNext(null);
            if(z) {
                this.disposed = true;
                Throwable throwable0 = this.error;
                if(throwable0 == null) {
                    this.downstream.onComplete();
                }
                else {
                    this.downstream.onError(throwable0);
                }
                this.worker.dispose();
                return;
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    public void drainNormal() {
        Object object0;
        o o0 = this.queue;
        H h0 = this.downstream;
        int v = 1;
        do {
            if(this.checkTerminated(this.done, o0.isEmpty(), h0)) {
                return;
            }
            while(true) {
                try {
                    boolean z = this.done;
                    object0 = o0.poll();
                }
                catch(Throwable throwable0) {
                    c.throwIfFatal(throwable0);
                    this.disposed = true;
                    this.upstream.dispose();
                    o0.clear();
                    h0.onError(throwable0);
                    this.worker.dispose();
                    return;
                }
                if(this.checkTerminated(z, object0 == null, h0)) {
                    return;
                }
                if(object0 == null) {
                    break;
                }
                h0.onNext(object0);
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isDisposed() {
        return this.disposed;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.schedule();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.error = throwable0;
        this.done = true;
        this.schedule();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        if(this.sourceMode != 2) {
            this.queue.offer(object0);
        }
        this.schedule();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            if(b0 instanceof j) {
                int v = ((j)b0).requestFusion(7);
                if(v == 1) {
                    this.sourceMode = 1;
                    this.queue = (j)b0;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    this.schedule();
                    return;
                }
                if(v == 2) {
                    this.sourceMode = 2;
                    this.queue = (j)b0;
                    this.downstream.onSubscribe(this);
                    return;
                }
            }
            this.queue = new io.reactivex.internal.queue.b(this.bufferSize);
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public Object poll() {
        return this.queue.poll();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public int requestFusion(int v) {
        if((v & 2) != 0) {
            this.outputFused = true;
            return 2;
        }
        return 0;
    }

    @Override
    public void run() {
        if(this.outputFused) {
            this.drainFused();
            return;
        }
        this.drainNormal();
    }

    public void schedule() {
        if(this.getAndIncrement() == 0) {
            this.worker.schedule(this);
        }
    }
}

