package io.reactivex.internal.util;

import F7.a;
import java.util.concurrent.atomic.AtomicInteger;
import oe.c;
import v7.H;

public abstract class i {
    public static void onComplete(c c0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
        if(atomicInteger0.getAndIncrement() == 0) {
            Throwable throwable0 = atomicThrowable0.terminate();
            if(throwable0 != null) {
                c0.onError(throwable0);
                return;
            }
            c0.onComplete();
        }
    }

    public static void onComplete(H h0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
        if(atomicInteger0.getAndIncrement() == 0) {
            Throwable throwable0 = atomicThrowable0.terminate();
            if(throwable0 != null) {
                h0.onError(throwable0);
                return;
            }
            h0.onComplete();
        }
    }

    public static void onError(c c0, Throwable throwable0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
        if(!atomicThrowable0.addThrowable(throwable0)) {
            a.onError(throwable0);
        }
        else if(atomicInteger0.getAndIncrement() == 0) {
            c0.onError(atomicThrowable0.terminate());
        }
    }

    public static void onError(H h0, Throwable throwable0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
        if(!atomicThrowable0.addThrowable(throwable0)) {
            a.onError(throwable0);
        }
        else if(atomicInteger0.getAndIncrement() == 0) {
            h0.onError(atomicThrowable0.terminate());
        }
    }

    public static void onNext(c c0, Object object0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
        if(atomicInteger0.get() == 0 && atomicInteger0.compareAndSet(0, 1)) {
            c0.onNext(object0);
            if(atomicInteger0.decrementAndGet() != 0) {
                Throwable throwable0 = atomicThrowable0.terminate();
                if(throwable0 != null) {
                    c0.onError(throwable0);
                    return;
                }
                c0.onComplete();
            }
        }
    }

    public static void onNext(H h0, Object object0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
        if(atomicInteger0.get() == 0 && atomicInteger0.compareAndSet(0, 1)) {
            h0.onNext(object0);
            if(atomicInteger0.decrementAndGet() != 0) {
                Throwable throwable0 = atomicThrowable0.terminate();
                if(throwable0 != null) {
                    h0.onError(throwable0);
                    return;
                }
                h0.onComplete();
            }
        }
    }
}

