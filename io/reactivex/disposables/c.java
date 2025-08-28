package io.reactivex.disposables;

import A7.a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.L;
import io.reactivex.internal.functions.N;
import java.util.concurrent.Future;
import oe.d;

public abstract class c {
    public static b disposed() {
        return EmptyDisposable.INSTANCE;
    }

    public static b empty() {
        return c.fromRunnable(L.EMPTY_RUNNABLE);
    }

    public static b fromAction(a a0) {
        N.requireNonNull(a0, "run is null");
        return new ActionDisposable(a0);
    }

    public static b fromFuture(Future future0) {
        N.requireNonNull(future0, "future is null");
        return c.fromFuture(future0, true);
    }

    public static b fromFuture(Future future0, boolean z) {
        N.requireNonNull(future0, "future is null");
        return new FutureDisposable(future0, z);
    }

    public static b fromRunnable(Runnable runnable0) {
        N.requireNonNull(runnable0, "run is null");
        return new RunnableDisposable(runnable0);
    }

    public static b fromSubscription(d d0) {
        N.requireNonNull(d0, "subscription is null");
        return new SubscriptionDisposable(d0);
    }
}

