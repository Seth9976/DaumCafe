package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.subscribers.h;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.o;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;

public final class y extends h implements b, d {
    public final Callable i;
    public final Callable j;
    public d k;
    public final AtomicReference l;
    public Collection m;

    public y(io.reactivex.subscribers.d d0, Callable callable0, Callable callable1) {
        super(d0, new a());
        this.l = new AtomicReference();
        this.i = callable0;
        this.j = callable1;
    }

    public final void G() {
        oe.b b0;
        Collection collection0;
        try {
            collection0 = (Collection)N.requireNonNull(this.i.call(), "The buffer supplied is null");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.cancel();
            this.d.onError(throwable0);
            return;
        }
        try {
            b0 = (oe.b)N.requireNonNull(this.j.call(), "The boundary publisher supplied is null");
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            this.f = true;
            this.k.cancel();
            this.d.onError(throwable1);
            return;
        }
        x x0 = new x(this);
        if(DisposableHelper.replace(this.l, x0)) {
            __monitor_enter(this);
            Collection collection1 = this.m;
            if(collection1 == null) {
                __monitor_exit(this);
                return;
            }
            this.m = collection0;
            __monitor_exit(this);
            b0.subscribe(x0);
            this.E(collection1, this);
        }
    }

    @Override  // io.reactivex.internal.subscribers.h
    public boolean accept(oe.c c0, Object object0) {
        return this.accept(c0, ((Collection)object0));
    }

    public boolean accept(oe.c c0, Collection collection0) {
        this.d.onNext(collection0);
        return true;
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.f) {
            this.f = true;
            this.k.cancel();
            DisposableHelper.dispose(this.l);
            if(this.enter()) {
                this.e.clear();
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.k.cancel();
        DisposableHelper.dispose(this.l);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.l.get() == DisposableHelper.DISPOSED;
    }

    @Override  // io.reactivex.internal.subscribers.h
    public void onComplete() {
        __monitor_enter(this);
        Collection collection0 = this.m;
        if(collection0 == null) {
            __monitor_exit(this);
            return;
        }
        this.m = null;
        __monitor_exit(this);
        this.e.offer(collection0);
        this.g = true;
        if(this.enter()) {
            o.drainMaxLoop(this.e, this.d, false, this, this);
        }
    }

    @Override  // io.reactivex.internal.subscribers.h
    public void onError(Throwable throwable0) {
        this.cancel();
        this.d.onError(throwable0);
    }

    @Override  // io.reactivex.internal.subscribers.h
    public void onNext(Object object0) {
        __monitor_enter(this);
        try {
            Collection collection0 = this.m;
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

    @Override  // io.reactivex.internal.subscribers.h
    public void onSubscribe(d d0) {
        oe.b b0;
        oe.c c0;
        if(!SubscriptionHelper.validate(this.k, d0)) {
            return;
        }
        try {
            this.k = d0;
            c0 = this.d;
            this.m = (Collection)N.requireNonNull(this.i.call(), "The buffer supplied is null");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.f = true;
            d0.cancel();
            EmptySubscription.error(throwable0, c0);
            return;
        }
        try {
            b0 = (oe.b)N.requireNonNull(this.j.call(), "The boundary publisher supplied is null");
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            this.f = true;
            d0.cancel();
            EmptySubscription.error(throwable1, c0);
            return;
        }
        x x0 = new x(this);
        this.l.set(x0);
        c0.onSubscribe(this);
        if(!this.f) {
            d0.request(0x7FFFFFFFFFFFFFFFL);
            b0.subscribe(x0);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.requested(v);
    }
}

