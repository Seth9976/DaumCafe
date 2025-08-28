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
import v7.M;

public final class e4 extends k implements b, Runnable {
    public final long h;
    public final TimeUnit i;
    public final M j;
    public final int k;
    public b l;
    public l m;
    public final SequentialDisposable n;
    public volatile boolean o;
    public static final Object p;

    static {
        e4.p = new Object();
    }

    public e4(g g0, long v, TimeUnit timeUnit0, M m0, int v1) {
        super(g0, new a());
        this.n = new SequentialDisposable();
        this.h = v;
        this.i = timeUnit0;
        this.j = m0;
        this.k = v1;
    }

    public final void G() {
        a a0 = (a)this.d;
        H h0 = this.c;
        l l0 = this.m;
        int v = 1;
        while(true) {
            boolean z = this.o;
            boolean z1 = this.f;
            Object object0 = a0.poll();
            Object object1 = e4.p;
            if(z1 && (object0 == null || object0 == object1)) {
                this.m = null;
                a0.clear();
                Throwable throwable0 = this.g;
                if(throwable0 == null) {
                    l0.onComplete();
                }
                else {
                    l0.onError(throwable0);
                }
                this.n.dispose();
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
                    this.l.dispose();
                }
                else {
                    l0 = l.create(this.k);
                    this.m = l0;
                    h0.onNext(l0);
                }
            }
            else {
                l0.onNext(object0);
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
        if(this.o) {
            return;
        }
        if(this.fastEnter()) {
            this.m.onNext(object0);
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
        if(DisposableHelper.validate(this.l, b0)) {
            this.l = b0;
            this.m = l.create(this.k);
            this.c.onSubscribe(this);
            this.c.onNext(this.m);
            if(!this.e) {
                b b1 = this.j.schedulePeriodicallyDirect(this, this.h, this.h, this.i);
                this.n.replace(b1);
            }
        }
    }

    @Override
    public void run() {
        if(this.e) {
            this.o = true;
        }
        this.d.offer(e4.p);
        if(this.enter()) {
            this.G();
        }
    }
}

