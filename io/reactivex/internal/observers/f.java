package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.internal.util.h;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import v7.Q;
import v7.d;
import v7.t;

public final class f extends CountDownLatch implements Q, d, t {
    public Object b;
    public Throwable c;
    public b d;
    public volatile boolean e;

    public f() {
        super(1);
    }

    public final void a() {
        this.e = true;
        b b0 = this.d;
        if(b0 != null) {
            b0.dispose();
        }
    }

    public boolean blockingAwait(long v, TimeUnit timeUnit0) {
        if(this.getCount() != 0L) {
            try {
                io.reactivex.internal.util.d.verifyNonBlocking();
                if(!this.await(v, timeUnit0)) {
                    this.a();
                    return false;
                }
            }
            catch(InterruptedException interruptedException0) {
                this.a();
                throw h.wrapOrThrow(interruptedException0);
            }
        }
        Throwable throwable0 = this.c;
        if(throwable0 != null) {
            throw h.wrapOrThrow(throwable0);
        }
        return true;
    }

    public Object blockingGet() {
        if(this.getCount() != 0L) {
            try {
                io.reactivex.internal.util.d.verifyNonBlocking();
                this.await();
            }
            catch(InterruptedException interruptedException0) {
                this.a();
                throw h.wrapOrThrow(interruptedException0);
            }
        }
        Throwable throwable0 = this.c;
        if(throwable0 != null) {
            throw h.wrapOrThrow(throwable0);
        }
        return this.b;
    }

    public Object blockingGet(Object object0) {
        if(this.getCount() != 0L) {
            try {
                io.reactivex.internal.util.d.verifyNonBlocking();
                this.await();
            }
            catch(InterruptedException interruptedException0) {
                this.a();
                throw h.wrapOrThrow(interruptedException0);
            }
        }
        Throwable throwable0 = this.c;
        if(throwable0 != null) {
            throw h.wrapOrThrow(throwable0);
        }
        return this.b == null ? object0 : this.b;
    }

    public Throwable blockingGetError() {
        if(this.getCount() != 0L) {
            try {
                io.reactivex.internal.util.d.verifyNonBlocking();
                this.await();
                return this.c;
            }
            catch(InterruptedException throwable0) {
                this.a();
                return throwable0;
            }
        }
        return this.c;
    }

    public Throwable blockingGetError(long v, TimeUnit timeUnit0) {
        if(this.getCount() == 0L) {
            return this.c;
        }
        else {
            try {
                io.reactivex.internal.util.d.verifyNonBlocking();
                if(!this.await(v, timeUnit0)) {
                    this.a();
                    throw h.wrapOrThrow(new TimeoutException(h.timeoutMessage(v, timeUnit0)));
                }
                return this.c;
            }
            catch(InterruptedException interruptedException0) {
            }
        }
        this.a();
        throw h.wrapOrThrow(interruptedException0);
    }

    @Override  // v7.d, v7.t
    public void onComplete() {
        this.countDown();
    }

    @Override  // v7.Q, v7.d, v7.t
    public void onError(Throwable throwable0) {
        this.c = throwable0;
        this.countDown();
    }

    @Override  // v7.Q, v7.d, v7.t
    public void onSubscribe(b b0) {
        this.d = b0;
        if(this.e) {
            b0.dispose();
        }
    }

    @Override  // v7.Q, v7.t
    public void onSuccess(Object object0) {
        this.b = object0;
        this.countDown();
    }
}

