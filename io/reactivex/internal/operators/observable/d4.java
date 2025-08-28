package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.observers.k;
import io.reactivex.internal.queue.a;
import io.reactivex.observers.g;
import io.reactivex.subjects.l;
import java.util.concurrent.TimeUnit;
import v7.H;
import v7.L;
import v7.M;

public final class d4 extends k implements b {
    public final long h;
    public final TimeUnit i;
    public final M j;
    public final int k;
    public final boolean l;
    public final long m;
    public final L n;
    public long o;
    public long p;
    public b q;
    public l r;
    public volatile boolean s;
    public final SequentialDisposable t;

    public d4(g g0, long v, TimeUnit timeUnit0, M m0, int v1, long v2, boolean z) {
        super(g0, new a());
        this.t = new SequentialDisposable();
        this.h = v;
        this.i = timeUnit0;
        this.j = m0;
        this.k = v1;
        this.m = v2;
        this.l = z;
        if(z) {
            this.n = m0.createWorker();
            return;
        }
        this.n = null;
    }

    public final void G() {
        a a0 = (a)this.d;
        H h0 = this.c;
        l l0 = this.r;
        int v = 1;
        while(true) {
            if(this.s) {
                this.q.dispose();
                a0.clear();
                DisposableHelper.dispose(this.t);
                L l1 = this.n;
                if(l1 != null) {
                    l1.dispose();
                }
                return;
            }
            boolean z = this.f;
            Object object0 = a0.poll();
            if(z && (object0 == null || object0 instanceof c4)) {
                this.r = null;
                a0.clear();
                Throwable throwable0 = this.g;
                if(throwable0 == null) {
                    l0.onComplete();
                }
                else {
                    l0.onError(throwable0);
                }
                DisposableHelper.dispose(this.t);
                L l2 = this.n;
                if(l2 != null) {
                    l2.dispose();
                }
                return;
            }
            if(object0 == null) {
                v = this.leave(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            if(!(object0 instanceof c4)) {
                l0.onNext(object0);
                long v1 = this.o + 1L;
                if(v1 >= this.m) {
                    ++this.p;
                    this.o = 0L;
                    l0.onComplete();
                    l0 = l.create(this.k);
                    this.r = l0;
                    this.c.onNext(l0);
                    if(!this.l) {
                        continue;
                    }
                    b b0 = (b)this.t.get();
                    b0.dispose();
                    c4 c40 = new c4(this.p, this);
                    b b1 = this.n.schedulePeriodically(c40, this.h, this.h, this.i);
                    if(this.t.compareAndSet(b0, b1)) {
                        continue;
                    }
                    b1.dispose();
                }
                else {
                    this.o = v1;
                }
            }
            else if(!this.l || this.p == ((c4)object0).b) {
                l0.onComplete();
                this.o = 0L;
                l0 = l.create(this.k);
                this.r = l0;
                h0.onNext(l0);
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.e = true;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.e;
    }

    @Override  // io.reactivex.internal.observers.k
    public void onComplete() {
        this.f = true;
        if(this.enter()) {
            this.G();
        }
        this.c.onComplete();
    }

    @Override  // io.reactivex.internal.observers.k
    public void onError(Throwable throwable0) {
        this.g = throwable0;
        this.f = true;
        if(this.enter()) {
            this.G();
        }
        this.c.onError(throwable0);
    }

    @Override  // io.reactivex.internal.observers.k
    public void onNext(Object object0) {
        if(this.s) {
            return;
        }
        if(this.fastEnter()) {
            l l0 = this.r;
            l0.onNext(object0);
            long v = this.o + 1L;
            if(v >= this.m) {
                ++this.p;
                this.o = 0L;
                l0.onComplete();
                l l1 = l.create(this.k);
                this.r = l1;
                this.c.onNext(l1);
                if(this.l) {
                    ((b)this.t.get()).dispose();
                    c4 c40 = new c4(this.p, this);
                    b b0 = this.n.schedulePeriodically(c40, this.h, this.h, this.i);
                    DisposableHelper.replace(this.t, b0);
                }
            }
            else {
                this.o = v;
            }
            if(this.leave(-1) == 0) {
                return;
            }
        }
        else {
            this.d.offer(object0);
            if(!this.enter()) {
                return;
            }
        }
        this.G();
    }

    @Override  // io.reactivex.internal.observers.k
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.q, b0)) {
            this.q = b0;
            H h0 = this.c;
            h0.onSubscribe(this);
            if(this.e) {
                return;
            }
            l l0 = l.create(this.k);
            this.r = l0;
            h0.onNext(l0);
            c4 c40 = new c4(this.p, this);
            b b1 = this.l ? this.n.schedulePeriodically(c40, this.h, this.h, this.i) : this.j.schedulePeriodicallyDirect(c40, this.h, this.h, this.i);
            this.t.replace(b1);
        }
    }
}

