package com.google.firebase.crashlytics.internal.common;

import Bd.g;
import N4.j;
import N4.k;
import Q3.K;
import android.annotation.SuppressLint;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public abstract class e0 {
    public static final ExecutorService a;

    static {
        e0.a = U.buildSingleThreadExecutorService("awaitEvenIfOnMainThread task continuation executor");
    }

    public static Object awaitEvenIfOnMainThread(j j0) {
        CountDownLatch countDownLatch0 = new CountDownLatch(1);
        g g0 = new g(countDownLatch0, 17);
        j0.continueWith(e0.a, g0);
        if(Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch0.await(3L, TimeUnit.SECONDS);
        }
        else {
            countDownLatch0.await(4L, TimeUnit.SECONDS);
        }
        if(j0.isSuccessful()) {
            return j0.getResult();
        }
        if(j0.isCanceled()) {
            throw new CancellationException("Task is already canceled");
        }
        if(!j0.isComplete()) {
            throw new TimeoutException();
        }
        throw new IllegalStateException(j0.getException());
    }

    public static boolean awaitUninterruptibly(CountDownLatch countDownLatch0, long v, TimeUnit timeUnit0) {
        boolean z1;
        try {
            boolean z = false;
            long v1 = timeUnit0.toNanos(v);
            long v2 = System.nanoTime() + v1;
            while(true) {
                try {
                    z1 = countDownLatch0.await(v1, TimeUnit.NANOSECONDS);
                    break;
                }
                catch(InterruptedException unused_ex) {
                    z = true;
                    v1 = v2 - System.nanoTime();
                }
            }
        }
        catch(Throwable throwable0) {
            if(z) {
                Thread.currentThread().interrupt();
            }
            throw throwable0;
        }
        if(z) {
            Thread.currentThread().interrupt();
        }
        return z1;
    }

    public static j callTask(Executor executor0, Callable callable0) {
        k k0 = new k();
        executor0.execute(new K(callable0, 8, executor0, k0));
        return k0.getTask();
    }

    @SuppressLint({"TaskMainThread"})
    public static j race(j j0, j j1) {
        k k0 = new k();
        d0 d00 = new d0(0, k0);
        j0.continueWith(d00);
        j1.continueWith(d00);
        return k0.getTask();
    }

    public static j race(Executor executor0, j j0, j j1) {
        k k0 = new k();
        d0 d00 = new d0(1, k0);
        j0.continueWith(executor0, d00);
        j1.continueWith(executor0, d00);
        return k0.getTask();
    }
}

