package io.reactivex.internal.operators.flowable;

import A7.o;
import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscribers.b;
import java.util.Collection;
import oe.c;

public final class t0 extends b {
    public final Collection g;
    public final o h;

    public t0(c c0, o o0, Collection collection0) {
        super(c0);
        this.h = o0;
        this.g = collection0;
    }

    @Override  // io.reactivex.internal.subscribers.b
    public void clear() {
        this.g.clear();
        super.clear();
    }

    @Override  // io.reactivex.internal.subscribers.b
    public void onComplete() {
        if(!this.e) {
            this.e = true;
            this.g.clear();
            this.b.onComplete();
        }
    }

    @Override  // io.reactivex.internal.subscribers.b
    public void onError(Throwable throwable0) {
        if(this.e) {
            a.onError(throwable0);
            return;
        }
        this.e = true;
        this.g.clear();
        this.b.onError(throwable0);
    }

    @Override  // io.reactivex.internal.subscribers.b
    public void onNext(Object object0) {
        if(this.e) {
            return;
        }
        c c0 = this.b;
        if(this.f == 0) {
            try {
                Object object1 = N.requireNonNull(this.h.apply(object0), "The keySelector returned a null key");
                if(this.g.add(object1)) {
                    goto label_10;
                }
                goto label_12;
            }
            catch(Throwable throwable0) {
                this.a(throwable0);
                return;
            }
        label_10:
            c0.onNext(object0);
            return;
        label_12:
            this.c.request(1L);
            return;
        }
        c0.onNext(null);
    }

    @Override  // io.reactivex.internal.subscribers.b
    public Object poll() {
        Object object0;
        while((object0 = this.d.poll()) != null) {
            Object object1 = N.requireNonNull(this.h.apply(object0), "The keySelector returned a null key");
            if(this.g.add(object1)) {
                break;
            }
            if(this.f == 2) {
                this.c.request(1L);
            }
        }
        return object0;
    }

    @Override  // io.reactivex.internal.subscribers.b
    public int requestFusion(int v) {
        return this.b(v);
    }
}

