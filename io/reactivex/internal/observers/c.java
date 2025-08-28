package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.internal.util.d;
import io.reactivex.internal.util.h;
import java.util.concurrent.CountDownLatch;
import v7.H;

public abstract class c extends CountDownLatch implements b, H {
    public Object b;
    public Throwable c;
    public b d;
    public volatile boolean e;

    public c() {
        super(1);
    }

    public final Object blockingGet() {
        if(this.getCount() != 0L) {
            try {
                d.verifyNonBlocking();
                this.await();
            }
            catch(InterruptedException interruptedException0) {
                this.dispose();
                throw h.wrapOrThrow(interruptedException0);
            }
        }
        Throwable throwable0 = this.c;
        if(throwable0 != null) {
            throw h.wrapOrThrow(throwable0);
        }
        return this.b;
    }

    @Override  // io.reactivex.disposables.b
    public final void dispose() {
        this.e = true;
        b b0 = this.d;
        if(b0 != null) {
            b0.dispose();
        }
    }

    @Override  // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.e;
    }

    @Override  // v7.H
    public final void onComplete() {
        this.countDown();
    }

    @Override  // v7.H
    public abstract void onError(Throwable arg1);

    @Override  // v7.H
    public abstract void onNext(Object arg1);

    @Override  // v7.H
    public final void onSubscribe(b b0) {
        this.d = b0;
        if(this.e) {
            b0.dispose();
        }
    }
}

