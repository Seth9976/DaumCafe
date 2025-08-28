package io.reactivex.internal.operators.observable;

import A7.d;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.functions.M;
import java.util.concurrent.atomic.AtomicInteger;
import v7.F;
import v7.Q;

final class ObservableSequenceEqualSingle.EqualCoordinator extends AtomicInteger implements b {
    volatile boolean cancelled;
    final d comparer;
    final Q downstream;
    final F first;
    final U2[] observers;
    final ArrayCompositeDisposable resources;
    final F second;
    private static final long serialVersionUID = -6178010334400373240L;
    Object v1;
    Object v2;

    public ObservableSequenceEqualSingle.EqualCoordinator(Q q0, int v, F f0, F f1, d d0) {
        super();
        this.downstream = q0;
        this.first = f0;
        this.second = f1;
        this.comparer = d0;
        U2[] arr_u2 = new U2[2];
        this.observers = arr_u2;
        arr_u2[0] = new U2(this, 0, v);
        arr_u2[1] = new U2(this, 1, v);
        this.resources = new ArrayCompositeDisposable(2);
    }

    public void cancel(io.reactivex.internal.queue.b b0, io.reactivex.internal.queue.b b1) {
        this.cancelled = true;
        b0.clear();
        b1.clear();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.resources.dispose();
            if(this.getAndIncrement() == 0) {
                this.observers[0].c.clear();
                this.observers[1].c.clear();
            }
        }
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        U2 u20 = this.observers[0];
        io.reactivex.internal.queue.b b0 = u20.c;
        U2 u21 = this.observers[1];
        io.reactivex.internal.queue.b b1 = u21.c;
        int v = 1;
        while(true) {
            if(this.cancelled) {
                b0.clear();
                b1.clear();
                return;
            }
            boolean z = u20.e;
            if(z) {
                Throwable throwable0 = u20.f;
                if(throwable0 != null) {
                    this.cancel(b0, b1);
                    this.downstream.onError(throwable0);
                    return;
                }
            }
            boolean z1 = u21.e;
            if(z1) {
                Throwable throwable1 = u21.f;
                if(throwable1 != null) {
                    this.cancel(b0, b1);
                    this.downstream.onError(throwable1);
                    return;
                }
            }
            if(this.v1 == null) {
                this.v1 = b0.poll();
            }
            int v1 = this.v1 == null ? 1 : 0;
            if(this.v2 == null) {
                this.v2 = b1.poll();
            }
            Object object0 = this.v2;
            int v2 = object0 == null ? 1 : 0;
            if(z && z1 && v1 != 0 && v2 != 0) {
                this.downstream.onSuccess(Boolean.TRUE);
                return;
            }
            if(z && z1 && v1 != v2) {
                this.cancel(b0, b1);
                this.downstream.onSuccess(Boolean.FALSE);
                return;
            }
            if(v1 == 0 && v2 == 0) {
                try {
                    if(!((M)this.comparer).test(this.v1, object0)) {
                        goto label_47;
                    }
                    goto label_50;
                }
                catch(Throwable throwable2) {
                    c.throwIfFatal(throwable2);
                    this.cancel(b0, b1);
                    this.downstream.onError(throwable2);
                    return;
                }
            label_47:
                this.cancel(b0, b1);
                this.downstream.onSuccess(Boolean.FALSE);
                return;
            label_50:
                this.v1 = null;
                this.v2 = null;
            }
            if(v1 != 0 || v2 != 0) {
                v = this.addAndGet(-v);
                if(v == 0) {
                    break;
                }
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    public boolean setDisposable(b b0, int v) {
        return this.resources.setResource(v, b0);
    }

    public void subscribe() {
        this.first.subscribe(this.observers[0]);
        this.second.subscribe(this.observers[1]);
    }
}

