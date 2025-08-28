package io.reactivex.internal.util;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.schedulers.s;
import java.util.concurrent.CountDownLatch;

public abstract class d {
    public static void awaitForComplete(CountDownLatch countDownLatch0, b b0) {
        if(countDownLatch0.getCount() == 0L) {
            return;
        }
        try {
            d.verifyNonBlocking();
            countDownLatch0.await();
        }
        catch(InterruptedException interruptedException0) {
            b0.dispose();
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for subscription to complete.", interruptedException0);
        }
    }

    public static void verifyNonBlocking() {
        if(a.isFailOnNonBlockingScheduler() && (Thread.currentThread() instanceof s || a.onBeforeBlocking())) {
            throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn\'t support blocking operators as they may lead to deadlock");
        }
    }
}

