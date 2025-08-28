package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.h;
import java.util.concurrent.CountDownLatch;
import oe.d;
import v7.o;

public abstract class c extends CountDownLatch implements o {
    public Object b;
    public Throwable c;
    public d d;

    public c() {
        super(1);
    }

    public final Object blockingGet() {
        if(this.getCount() != 0L) {
            try {
                io.reactivex.internal.util.d.verifyNonBlocking();
                this.await();
            }
            catch(InterruptedException interruptedException0) {
                d d0 = this.d;
                this.d = SubscriptionHelper.CANCELLED;
                if(d0 != null) {
                    d0.cancel();
                }
                throw h.wrapOrThrow(interruptedException0);
            }
        }
        Throwable throwable0 = this.c;
        if(throwable0 != null) {
            throw h.wrapOrThrow(throwable0);
        }
        return this.b;
    }

    @Override  // v7.o
    public final void onComplete() {
        this.countDown();
    }

    @Override  // v7.o
    public abstract void onError(Throwable arg1);

    @Override  // v7.o
    public abstract void onNext(Object arg1);

    @Override  // v7.o
    public final void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.d, d0)) {
            this.d = d0;
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

