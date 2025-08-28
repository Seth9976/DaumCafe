package io.reactivex.internal.operators.single;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import java.util.Iterator;
import v7.H;
import v7.Q;

final class SingleFlatMapIterableObservable.FlatMapIterableObserver extends BasicIntQueueDisposable implements Q {
    volatile boolean cancelled;
    final H downstream;
    volatile Iterator it;
    final o mapper;
    boolean outputFused;
    private static final long serialVersionUID = 0x83F2FC6FAA158152L;
    b upstream;

    public SingleFlatMapIterableObservable.FlatMapIterableObserver(H h0, o o0) {
        super();
        this.downstream = h0;
        this.mapper = o0;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void clear() {
        this.it = null;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.upstream = DisposableHelper.DISPOSED;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isEmpty() {
        return this.it == null;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.upstream = DisposableHelper.DISPOSED;
        this.downstream.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        Object object1;
        Iterator iterator0;
        H h0;
        try {
            h0 = this.downstream;
            iterator0 = ((Iterable)this.mapper.apply(object0)).iterator();
            if(!iterator0.hasNext()) {
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.downstream.onError(throwable0);
            return;
        }
    label_8:
        h0.onComplete();
        return;
    label_10:
        if(this.outputFused) {
            this.it = iterator0;
            h0.onNext(null);
            h0.onComplete();
            return;
        }
        while(true) {
            if(this.cancelled) {
                return;
            }
            try {
                object1 = iterator0.next();
            }
            catch(Throwable throwable1) {
                c.throwIfFatal(throwable1);
                h0.onError(throwable1);
                return;
            }
            h0.onNext(object1);
            if(this.cancelled) {
                return;
            }
            try {
                if(iterator0.hasNext()) {
                    continue;
                }
                goto label_32;
            }
            catch(Throwable throwable2) {
            }
            break;
        }
        c.throwIfFatal(throwable2);
        h0.onError(throwable2);
        return;
    label_32:
        h0.onComplete();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public Object poll() {
        Iterator iterator0 = this.it;
        if(iterator0 != null) {
            Object object0 = iterator0.next();
            Object object1 = N.requireNonNull(object0, "The iterator returned a null value");
            if(!iterator0.hasNext()) {
                this.it = null;
            }
            return object1;
        }
        return null;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public int requestFusion(int v) {
        if((v & 2) != 0) {
            this.outputFused = true;
            return 2;
        }
        return 0;
    }
}

