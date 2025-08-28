package io.reactivex.internal.schedulers;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.L;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

public final class l implements b, Callable {
    public final Runnable b;
    public final AtomicReference c;
    public final AtomicReference d;
    public final ExecutorService e;
    public Thread f;
    public static final FutureTask g;

    static {
        l.g = new FutureTask(L.EMPTY_RUNNABLE, null);
    }

    public l(Runnable runnable0, ExecutorService executorService0) {
        super();
        this.b = runnable0;
        this.d = new AtomicReference();
        this.c = new AtomicReference();
        this.e = executorService0;
    }

    public final void a(Future future0) {
        while(true) {
            AtomicReference atomicReference0 = this.d;
            Future future1 = (Future)atomicReference0.get();
            if(future1 == l.g) {
                future0.cancel(this.f != Thread.currentThread());
                return;
            }
            do {
                if(atomicReference0.compareAndSet(future1, future0)) {
                    return;
                }
            }
            while(atomicReference0.get() == future1);
        }
    }

    @Override
    public Object call() {
        return this.call();
    }

    public Void call() {
        try {
            this.f = Thread.currentThread();
            this.b.run();
            Future future0 = this.e.submit(this);
            while(true) {
                AtomicReference atomicReference0 = this.c;
                Future future1 = (Future)atomicReference0.get();
                if(future1 == l.g) {
                    future0.cancel(this.f != Thread.currentThread());
                    this.f = null;
                    return null;
                }
                do {
                    if(atomicReference0.compareAndSet(future1, future0)) {
                        this.f = null;
                        return null;
                    }
                }
                while(atomicReference0.get() == future1);
            }
        }
        catch(Throwable throwable0) {
        }
        this.f = null;
        a.onError(throwable0);
        return null;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        FutureTask futureTask0 = l.g;
        Future future0 = (Future)this.d.getAndSet(futureTask0);
        boolean z = false;
        if(future0 != null && future0 != futureTask0) {
            future0.cancel(this.f != Thread.currentThread());
        }
        Future future1 = (Future)this.c.getAndSet(futureTask0);
        if(future1 != null && future1 != futureTask0) {
            if(this.f != Thread.currentThread()) {
                z = true;
            }
            future1.cancel(z);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d.get() == l.g;
    }
}

