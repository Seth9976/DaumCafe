package io.reactivex.internal.operators.flowable;

import C7.n;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.subscribers.h;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.l;
import java.util.concurrent.TimeUnit;
import oe.c;
import oe.d;
import v7.M;

public final class f4 extends h implements Runnable, d {
    public final long i;
    public final TimeUnit j;
    public final M k;
    public final int l;
    public d m;
    public l n;
    public final SequentialDisposable o;
    public volatile boolean p;
    public static final Object q;

    static {
        f4.q = new Object();
    }

    public f4(io.reactivex.subscribers.d d0, long v, TimeUnit timeUnit0, M m0, int v1) {
        super(d0, new a());
        this.o = new SequentialDisposable();
        this.i = v;
        this.j = timeUnit0;
        this.k = m0;
        this.l = v1;
    }

    public final void G() {
        n n0 = this.e;
        c c0 = this.d;
        l l0 = this.n;
        int v = 1;
        while(true) {
            boolean z = this.p;
            boolean z1 = this.g;
            Object object0 = n0.poll();
            Object object1 = f4.q;
            if(z1 && (object0 == null || object0 == object1)) {
                this.n = null;
                n0.clear();
                Throwable throwable0 = this.h;
                if(throwable0 == null) {
                    l0.onComplete();
                }
                else {
                    l0.onError(throwable0);
                }
                this.o.dispose();
                return;
            }
            if(object0 == null) {
                v = this.leave(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            if(object0 == object1) {
                l0.onComplete();
                if(z) {
                    this.m.cancel();
                    continue;
                }
                else {
                    l0 = l.create(this.l);
                    this.n = l0;
                    long v1 = this.requested();
                    if(v1 != 0L) {
                        c0.onNext(l0);
                        if(v1 == 0x7FFFFFFFFFFFFFFFL) {
                            continue;
                        }
                        this.produced(1L);
                        continue;
                    }
                    this.n = null;
                    this.e.clear();
                    this.m.cancel();
                    c0.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                    this.o.dispose();
                    return;
                }
            }
            l0.onNext(object0);
        }
    }

    @Override  // oe.d
    public void cancel() {
        this.f = true;
    }

    @Override  // io.reactivex.internal.subscribers.h
    public void onComplete() {
        this.g = true;
        if(this.enter()) {
            this.G();
        }
        this.d.onComplete();
    }

    @Override  // io.reactivex.internal.subscribers.h
    public void onError(Throwable throwable0) {
        this.h = throwable0;
        this.g = true;
        if(this.enter()) {
            this.G();
        }
        this.d.onError(throwable0);
    }

    @Override  // io.reactivex.internal.subscribers.h
    public void onNext(Object object0) {
        if(this.p) {
            return;
        }
        if(this.fastEnter()) {
            this.n.onNext(object0);
            if(this.leave(-1) == 0) {
                return;
            }
        }
        else {
            this.e.offer(object0);
            if(!this.enter()) {
                return;
            }
        }
        this.G();
    }

    @Override  // io.reactivex.internal.subscribers.h
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.m, d0)) {
            this.m = d0;
            this.n = l.create(this.l);
            c c0 = this.d;
            c0.onSubscribe(this);
            long v = this.requested();
            if(v == 0L) {
                this.f = true;
                d0.cancel();
                c0.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
            }
            else {
                c0.onNext(this.n);
                if(v != 0x7FFFFFFFFFFFFFFFL) {
                    this.produced(1L);
                }
                if(!this.f) {
                    b b0 = this.k.schedulePeriodicallyDirect(this, this.i, this.i, this.j);
                    if(this.o.replace(b0)) {
                        d0.request(0x7FFFFFFFFFFFFFFFL);
                    }
                }
            }
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.requested(v);
    }

    @Override
    public void run() {
        if(this.f) {
            this.p = true;
        }
        this.e.offer(f4.q);
        if(this.enter()) {
            this.G();
        }
    }
}

