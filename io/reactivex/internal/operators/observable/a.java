package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.observers.k;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.util.o;
import io.reactivex.observers.g;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

public final class A extends k implements b {
    public final Callable h;
    public final Callable i;
    public b j;
    public final AtomicReference k;
    public Collection l;

    public A(g g0, Callable callable0, Callable callable1) {
        super(g0, new a());
        this.k = new AtomicReference();
        this.h = callable0;
        this.i = callable1;
    }

    public final void G() {
        F f0;
        Collection collection0;
        try {
            collection0 = (Collection)N.requireNonNull(this.h.call(), "The buffer supplied is null");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.dispose();
            this.c.onError(throwable0);
            return;
        }
        try {
            f0 = (F)N.requireNonNull(this.i.call(), "The boundary ObservableSource supplied is null");
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            this.e = true;
            this.j.dispose();
            this.c.onError(throwable1);
            return;
        }
        z z0 = new z(this);
        if(DisposableHelper.replace(this.k, z0)) {
            __monitor_enter(this);
            Collection collection1 = this.l;
            if(collection1 == null) {
                __monitor_exit(this);
                return;
            }
            this.l = collection0;
            __monitor_exit(this);
            f0.subscribe(z0);
            this.E(collection1, this);
        }
    }

    @Override  // io.reactivex.internal.observers.k
    public void accept(H h0, Object object0) {
        this.accept(h0, ((Collection)object0));
    }

    public void accept(H h0, Collection collection0) {
        this.c.onNext(collection0);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.e) {
            this.e = true;
            this.j.dispose();
            DisposableHelper.dispose(this.k);
            if(this.enter()) {
                this.d.clear();
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.e;
    }

    @Override  // io.reactivex.internal.observers.k
    public void onComplete() {
        __monitor_enter(this);
        Collection collection0 = this.l;
        if(collection0 == null) {
            __monitor_exit(this);
            return;
        }
        this.l = null;
        __monitor_exit(this);
        this.d.offer(collection0);
        this.f = true;
        if(this.enter()) {
            o.drainLoop(this.d, this.c, false, this, this);
        }
    }

    @Override  // io.reactivex.internal.observers.k
    public void onError(Throwable throwable0) {
        this.dispose();
        this.c.onError(throwable0);
    }

    @Override  // io.reactivex.internal.observers.k
    public void onNext(Object object0) {
        __monitor_enter(this);
        try {
            Collection collection0 = this.l;
            if(collection0 != null) {
                collection0.add(object0);
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_8:
        __monitor_exit(this);
        return;
    label_10:
        __monitor_exit(this);
    }

    @Override  // io.reactivex.internal.observers.k
    public void onSubscribe(b b0) {
        F f0;
        H h0;
        if(DisposableHelper.validate(this.j, b0)) {
            try {
                this.j = b0;
                h0 = this.c;
                this.l = (Collection)N.requireNonNull(this.h.call(), "The buffer supplied is null");
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                this.e = true;
                b0.dispose();
                EmptyDisposable.error(throwable0, h0);
                return;
            }
            try {
                f0 = (F)N.requireNonNull(this.i.call(), "The boundary ObservableSource supplied is null");
            }
            catch(Throwable throwable1) {
                c.throwIfFatal(throwable1);
                this.e = true;
                b0.dispose();
                EmptyDisposable.error(throwable1, h0);
                return;
            }
            z z0 = new z(this);
            this.k.set(z0);
            h0.onSubscribe(this);
            if(!this.e) {
                f0.subscribe(z0);
            }
        }
    }
}

