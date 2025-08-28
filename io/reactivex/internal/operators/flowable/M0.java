package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import oe.c;
import oe.d;
import v7.L;
import v7.o;

public final class m0 implements d, o {
    public final c b;
    public final long c;
    public final TimeUnit d;
    public final L e;
    public final boolean f;
    public d g;

    public m0(c c0, long v, TimeUnit timeUnit0, L l0, boolean z) {
        super();
        this.b = c0;
        this.c = v;
        this.d = timeUnit0;
        this.e = l0;
        this.f = z;
    }

    @Override  // oe.d
    public void cancel() {
        this.g.cancel();
        this.e.dispose();
    }

    @Override  // v7.o
    public void onComplete() {
        j0 j00 = new j0(this);
        this.e.schedule(j00, this.c, this.d);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        k0 k00 = new k0(this, throwable0);
        this.e.schedule(k00, (this.f ? this.c : 0L), this.d);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        l0 l00 = new l0(this, object0);
        this.e.schedule(l00, this.c, this.d);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.g, d0)) {
            this.g = d0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.g.request(v);
    }
}

