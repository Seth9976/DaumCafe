package io.reactivex.internal.operators.observable;

import A7.a;
import C7.j;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import v7.H;

final class ObservableDoFinally.DoFinallyObserver extends BasicIntQueueDisposable implements H {
    final H downstream;
    final a onFinally;
    j qd;
    private static final long serialVersionUID = 0x3907BA0B13897E3DL;
    boolean syncFused;
    b upstream;

    public ObservableDoFinally.DoFinallyObserver(H h0, a a0) {
        super();
        this.downstream = h0;
        this.onFinally = a0;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void clear() {
        this.qd.clear();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void dispose() {
        this.upstream.dispose();
        this.runFinally();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isEmpty() {
        return this.qd.isEmpty();
    }

    @Override  // v7.H
    public void onComplete() {
        this.downstream.onComplete();
        this.runFinally();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
        this.runFinally();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            if(b0 instanceof j) {
                this.qd = (j)b0;
            }
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public Object poll() {
        Object object0 = this.qd.poll();
        if(object0 == null && this.syncFused) {
            this.runFinally();
        }
        return object0;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public int requestFusion(int v) {
        j j0 = this.qd;
        boolean z = false;
        if(j0 != null && (v & 4) == 0) {
            int v1 = j0.requestFusion(v);
            if(v1 != 0) {
                if(v1 == 1) {
                    z = true;
                }
                this.syncFused = z;
            }
            return v1;
        }
        return 0;
    }

    public void runFinally() {
        if(this.compareAndSet(0, 1)) {
            try {
                this.onFinally.run();
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                F7.a.onError(throwable0);
            }
        }
    }
}

