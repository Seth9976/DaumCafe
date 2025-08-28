package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.k;
import io.reactivex.internal.queue.a;
import io.reactivex.observers.g;
import io.reactivex.subjects.l;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import v7.H;
import v7.L;

public final class h4 extends k implements b, Runnable {
    public final long h;
    public final long i;
    public final TimeUnit j;
    public final L k;
    public final int l;
    public final LinkedList m;
    public b n;
    public volatile boolean o;

    public h4(g g0, long v, long v1, TimeUnit timeUnit0, L l0, int v2) {
        super(g0, new a());
        this.h = v;
        this.i = v1;
        this.j = timeUnit0;
        this.k = l0;
        this.l = v2;
        this.m = new LinkedList();
    }

    public final void G() {
        a a0 = (a)this.d;
        H h0 = this.c;
        LinkedList linkedList0 = this.m;
        int v = 1;
        while(true) {
            if(this.o) {
                this.n.dispose();
                a0.clear();
                linkedList0.clear();
                this.k.dispose();
                return;
            }
            boolean z = this.f;
            Object object0 = a0.poll();
            if(z && (object0 == null || object0 instanceof g4)) {
                a0.clear();
                Throwable throwable0 = this.g;
                if(throwable0 == null) {
                    for(Object object2: linkedList0) {
                        ((l)object2).onComplete();
                    }
                }
                else {
                    for(Object object1: linkedList0) {
                        ((l)object1).onError(throwable0);
                    }
                }
                linkedList0.clear();
                this.k.dispose();
                return;
            }
            if(object0 == null) {
                v = this.leave(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            if(!(object0 instanceof g4)) {
                for(Object object3: linkedList0) {
                    ((l)object3).onNext(object0);
                }
            }
            else if(!((g4)object0).b) {
                linkedList0.remove(((g4)object0).a);
                ((g4)object0).a.onComplete();
                if(!linkedList0.isEmpty() || !this.e) {
                    continue;
                }
                this.o = true;
            }
            else if(!this.e) {
                l l0 = l.create(this.l);
                linkedList0.add(l0);
                h0.onNext(l0);
                f4 f40 = new f4(this, l0);
                this.k.schedule(f40, this.h, this.j);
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
        if(this.fastEnter()) {
            for(Object object1: this.m) {
                ((l)object1).onNext(object0);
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
        if(DisposableHelper.validate(this.n, b0)) {
            this.n = b0;
            this.c.onSubscribe(this);
            if(this.e) {
                return;
            }
            l l0 = l.create(this.l);
            this.m.add(l0);
            this.c.onNext(l0);
            f4 f40 = new f4(this, l0);
            this.k.schedule(f40, this.h, this.j);
            this.k.schedulePeriodically(this, this.i, this.i, this.j);
        }
    }

    @Override
    public void run() {
        g4 g40 = new g4(l.create(this.l), true);
        if(!this.e) {
            this.d.offer(g40);
        }
        if(this.enter()) {
            this.G();
        }
    }
}

