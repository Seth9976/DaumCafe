package io.reactivex.internal.schedulers;

import B7.a;
import io.reactivex.disposables.b;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ScheduledRunnable extends AtomicReferenceArray implements b, Runnable, Callable {
    static final Object ASYNC_DISPOSED = null;
    static final Object DONE = null;
    static final int FUTURE_INDEX = 1;
    static final Object PARENT_DISPOSED = null;
    static final int PARENT_INDEX = 0;
    static final Object SYNC_DISPOSED = null;
    static final int THREAD_INDEX = 2;
    final Runnable actual;
    private static final long serialVersionUID = 0xAB1098E7DBF903DBL;

    static {
        ScheduledRunnable.PARENT_DISPOSED = new Object();
        ScheduledRunnable.SYNC_DISPOSED = new Object();
        ScheduledRunnable.ASYNC_DISPOSED = new Object();
        ScheduledRunnable.DONE = new Object();
    }

    public ScheduledRunnable(Runnable runnable0, a a0) {
        super(3);
        this.actual = runnable0;
        this.lazySet(0, a0);
    }

    @Override
    public Object call() {
        this.run();
        return null;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        Object object0;
        while((object0 = this.get(1)) != ScheduledRunnable.DONE) {
            Object object1 = ScheduledRunnable.SYNC_DISPOSED;
            if(object0 == object1) {
                break;
            }
            Object object2 = ScheduledRunnable.ASYNC_DISPOSED;
            if(object0 == object2) {
                break;
            }
            boolean z = this.get(2) != Thread.currentThread();
            if(z) {
                object1 = object2;
            }
            if(this.compareAndSet(1, object0, object1)) {
                if(object0 == null) {
                    break;
                }
                ((Future)object0).cancel(z);
                break;
            }
        }
        Object object3;
        while((object3 = this.get(0)) != ScheduledRunnable.DONE) {
            Object object4 = ScheduledRunnable.PARENT_DISPOSED;
            if(object3 == object4 || object3 == null) {
                break;
            }
            if(this.compareAndSet(0, object3, object4)) {
                ((a)object3).delete(this);
                return;
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        Object object0 = this.get(0);
        return object0 == ScheduledRunnable.PARENT_DISPOSED || object0 == ScheduledRunnable.DONE;
    }

    @Override
    public void run() {
        this.lazySet(2, Thread.currentThread());
        try {
            this.actual.run();
        }
        catch(Throwable throwable0) {
            try {
                F7.a.onError(throwable0);
            }
            catch(Throwable throwable1) {
                this.lazySet(2, null);
                Object object0 = this.get(0);
                if(object0 != ScheduledRunnable.PARENT_DISPOSED && this.compareAndSet(0, object0, ScheduledRunnable.DONE) && object0 != null) {
                    ((a)object0).delete(this);
                }
                do {
                    Object object1 = this.get(1);
                }
                while(object1 != ScheduledRunnable.SYNC_DISPOSED && object1 != ScheduledRunnable.ASYNC_DISPOSED && !this.compareAndSet(1, object1, ScheduledRunnable.DONE));
                throw throwable1;
            }
        }
        this.lazySet(2, null);
        Object object2 = this.get(0);
        if(object2 != ScheduledRunnable.PARENT_DISPOSED && this.compareAndSet(0, object2, ScheduledRunnable.DONE) && object2 != null) {
            ((a)object2).delete(this);
        }
        do {
            Object object3 = this.get(1);
        }
        while(object3 != ScheduledRunnable.SYNC_DISPOSED && object3 != ScheduledRunnable.ASYNC_DISPOSED && !this.compareAndSet(1, object3, ScheduledRunnable.DONE));
    }

    public void setFuture(Future future0) {
        do {
            Object object0 = this.get(1);
            if(object0 == ScheduledRunnable.DONE) {
                return;
            }
            if(object0 == ScheduledRunnable.SYNC_DISPOSED) {
                future0.cancel(false);
                return;
            }
            if(object0 == ScheduledRunnable.ASYNC_DISPOSED) {
                future0.cancel(true);
                return;
            }
        }
        while(!this.compareAndSet(1, object0, future0));
    }
}

