package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.observers.a;
import java.util.Collection;
import v7.H;

public final class v0 extends a {
    public final Collection g;
    public final o h;

    public v0(H h0, o o0, Collection collection0) {
        super(h0);
        this.h = o0;
        this.g = collection0;
    }

    @Override  // io.reactivex.internal.observers.a
    public void clear() {
        this.g.clear();
        super.clear();
    }

    @Override  // io.reactivex.internal.observers.a
    public void onComplete() {
        if(!this.e) {
            this.e = true;
            this.g.clear();
            this.b.onComplete();
        }
    }

    @Override  // io.reactivex.internal.observers.a
    public void onError(Throwable throwable0) {
        if(this.e) {
            F7.a.onError(throwable0);
            return;
        }
        this.e = true;
        this.g.clear();
        this.b.onError(throwable0);
    }

    @Override  // io.reactivex.internal.observers.a
    public void onNext(Object object0) {
        if(this.e) {
            return;
        }
        H h0 = this.b;
        if(this.f == 0) {
            try {
                Object object1 = N.requireNonNull(this.h.apply(object0), "The keySelector returned a null key");
                if(this.g.add(object1)) {
                    goto label_10;
                }
            }
            catch(Throwable throwable0) {
                this.a(throwable0);
            }
            return;
        label_10:
            h0.onNext(object0);
        }
        else {
            h0.onNext(null);
        }
    }

    @Override  // io.reactivex.internal.observers.a
    public Object poll() {
        Object object0;
        do {
            object0 = this.d.poll();
            if(object0 == null) {
                break;
            }
            Object object1 = N.requireNonNull(this.h.apply(object0), "The keySelector returned a null key");
        }
        while(!this.g.add(object1));
        return object0;
    }

    @Override  // io.reactivex.internal.observers.a
    public int requestFusion(int v) {
        return this.b(v);
    }
}

