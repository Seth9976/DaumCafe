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
import v7.L;
import v7.M;

public final class e4 extends h implements d {
    public final long i;
    public final TimeUnit j;
    public final M k;
    public final int l;
    public final boolean m;
    public final long n;
    public final L o;
    public long p;
    public long q;
    public d r;
    public l s;
    public volatile boolean t;
    public final SequentialDisposable u;

    public e4(io.reactivex.subscribers.d d0, long v, TimeUnit timeUnit0, M m0, int v1, long v2, boolean z) {
        super(d0, new a());
        this.u = new SequentialDisposable();
        this.i = v;
        this.j = timeUnit0;
        this.k = m0;
        this.l = v1;
        this.n = v2;
        this.m = z;
        if(z) {
            this.o = m0.createWorker();
            return;
        }
        this.o = null;
    }

    public final void G() {
        n n0 = this.e;
        c c0 = this.d;
        l l0 = this.s;
        int v = 1;
        while(true) {
            if(this.t) {
                this.r.cancel();
                n0.clear();
                this.disposeTimer();
                return;
            }
            boolean z = this.g;
            Object object0 = n0.poll();
            if(z && (object0 == null || object0 instanceof d4)) {
                this.s = null;
                n0.clear();
                Throwable throwable0 = this.h;
                if(throwable0 == null) {
                    l0.onComplete();
                }
                else {
                    l0.onError(throwable0);
                }
                this.disposeTimer();
                return;
            }
            if(object0 == null) {
                v = this.leave(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            if(object0 instanceof d4) {
                if(this.m && this.q != ((d4)object0).b) {
                    continue;
                }
                l0.onComplete();
                this.p = 0L;
                l0 = l.create(this.l);
                this.s = l0;
                long v1 = this.requested();
                if(v1 != 0L) {
                    c0.onNext(l0);
                    if(v1 == 0x7FFFFFFFFFFFFFFFL) {
                        continue;
                    }
                    this.produced(1L);
                    continue;
                }
                this.s = null;
                this.e.clear();
                this.r.cancel();
                c0.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                this.disposeTimer();
                return;
            }
            l0.onNext(object0);
            long v2 = this.p + 1L;
            if(v2 >= this.n) {
                ++this.q;
                this.p = 0L;
                l0.onComplete();
                long v3 = this.requested();
                if(v3 != 0L) {
                    l0 = l.create(this.l);
                    this.s = l0;
                    this.d.onNext(l0);
                    if(v3 != 0x7FFFFFFFFFFFFFFFL) {
                        this.produced(1L);
                    }
                    if(!this.m) {
                        continue;
                    }
                    ((b)this.u.get()).dispose();
                    d4 d40 = new d4(this.q, this);
                    b b0 = this.o.schedulePeriodically(d40, this.i, this.i, this.j);
                    this.u.replace(b0);
                    continue;
                }
                this.s = null;
                this.r.cancel();
                MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Could not deliver window due to lack of requests");
                this.d.onError(missingBackpressureException0);
                this.disposeTimer();
                return;
            }
            this.p = v2;
        }
    }

    @Override  // oe.d
    public void cancel() {
        this.f = true;
    }

    public void disposeTimer() {
        this.u.dispose();
        L l0 = this.o;
        if(l0 != null) {
            l0.dispose();
        }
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
        if(this.t) {
            return;
        }
        if(this.fastEnter()) {
            l l0 = this.s;
            l0.onNext(object0);
            long v = this.p + 1L;
            if(v >= this.n) {
                ++this.q;
                this.p = 0L;
                l0.onComplete();
                long v1 = this.requested();
                if(v1 == 0L) {
                    goto label_23;
                }
                l l1 = l.create(this.l);
                this.s = l1;
                this.d.onNext(l1);
                if(v1 != 0x7FFFFFFFFFFFFFFFL) {
                    this.produced(1L);
                }
                if(this.m) {
                    ((b)this.u.get()).dispose();
                    d4 d40 = new d4(this.q, this);
                    b b0 = this.o.schedulePeriodically(d40, this.i, this.i, this.j);
                    this.u.replace(b0);
                    goto label_30;
                label_23:
                    this.s = null;
                    this.r.cancel();
                    MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Could not deliver window due to lack of requests");
                    this.d.onError(missingBackpressureException0);
                    this.disposeTimer();
                    return;
                }
            }
            else {
                this.p = v;
            }
        label_30:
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
        if(SubscriptionHelper.validate(this.r, d0)) {
            this.r = d0;
            c c0 = this.d;
            c0.onSubscribe(this);
            if(this.f) {
                return;
            }
            l l0 = l.create(this.l);
            this.s = l0;
            long v = this.requested();
            if(v == 0L) {
                this.f = true;
                d0.cancel();
                c0.onError(new MissingBackpressureException("Could not deliver initial window due to lack of requests."));
            }
            else {
                c0.onNext(l0);
                if(v != 0x7FFFFFFFFFFFFFFFL) {
                    this.produced(1L);
                }
                d4 d40 = new d4(this.q, this);
                b b0 = this.m ? this.o.schedulePeriodically(d40, this.i, this.i, this.j) : this.k.schedulePeriodicallyDirect(d40, this.i, this.i, this.j);
                if(this.u.replace(b0)) {
                    d0.request(0x7FFFFFFFFFFFFFFFL);
                }
            }
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.requested(v);
    }
}

