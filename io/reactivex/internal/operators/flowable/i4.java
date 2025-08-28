package io.reactivex.internal.operators.flowable;

import C7.n;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.subscribers.h;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.l;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import oe.c;
import oe.d;
import v7.L;

public final class i4 extends h implements Runnable, d {
    public final long i;
    public final long j;
    public final TimeUnit k;
    public final L l;
    public final int m;
    public final LinkedList n;
    public d o;
    public volatile boolean p;

    public i4(io.reactivex.subscribers.d d0, long v, long v1, TimeUnit timeUnit0, L l0, int v2) {
        super(d0, new a());
        this.i = v;
        this.j = v1;
        this.k = timeUnit0;
        this.l = l0;
        this.m = v2;
        this.n = new LinkedList();
    }

    public final void G() {
        n n0 = this.e;
        c c0 = this.d;
        LinkedList linkedList0 = this.n;
        int v = 1;
        while(true) {
            if(this.p) {
                this.o.cancel();
                n0.clear();
                linkedList0.clear();
                this.l.dispose();
                return;
            }
            boolean z = this.g;
            Object object0 = n0.poll();
            if(z && (object0 == null || object0 instanceof h4)) {
                n0.clear();
                Throwable throwable0 = this.h;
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
                this.l.dispose();
                return;
            }
            if(object0 == null) {
                v = this.leave(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            if(!(object0 instanceof h4)) {
                for(Object object3: linkedList0) {
                    ((l)object3).onNext(object0);
                }
            }
            else if(!((h4)object0).b) {
                linkedList0.remove(((h4)object0).a);
                ((h4)object0).a.onComplete();
                if(!linkedList0.isEmpty() || !this.f) {
                    continue;
                }
                this.p = true;
            }
            else if(!this.f) {
                long v1 = this.requested();
                if(v1 == 0L) {
                    c0.onError(new MissingBackpressureException("Can\'t emit window due to lack of requests"));
                }
                else {
                    l l0 = l.create(this.m);
                    linkedList0.add(l0);
                    c0.onNext(l0);
                    if(v1 != 0x7FFFFFFFFFFFFFFFL) {
                        this.produced(1L);
                    }
                    g4 g40 = new g4(this, l0);
                    this.l.schedule(g40, this.i, this.k);
                }
            }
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
        if(this.fastEnter()) {
            for(Object object1: this.n) {
                ((l)object1).onNext(object0);
            }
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
        if(SubscriptionHelper.validate(this.o, d0)) {
            this.o = d0;
            this.d.onSubscribe(this);
            if(this.f) {
                return;
            }
            long v = this.requested();
            if(v != 0L) {
                l l0 = l.create(this.m);
                this.n.add(l0);
                this.d.onNext(l0);
                if(v != 0x7FFFFFFFFFFFFFFFL) {
                    this.produced(1L);
                }
                g4 g40 = new g4(this, l0);
                this.l.schedule(g40, this.i, this.k);
                this.l.schedulePeriodically(this, this.j, this.j, this.k);
                d0.request(0x7FFFFFFFFFFFFFFFL);
                return;
            }
            d0.cancel();
            MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Could not emit the first window due to lack of requests");
            this.d.onError(missingBackpressureException0);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.requested(v);
    }

    @Override
    public void run() {
        h4 h40 = new h4(l.create(this.m), true);
        if(!this.f) {
            this.e.offer(h40);
        }
        if(this.enter()) {
            this.G();
        }
    }
}

