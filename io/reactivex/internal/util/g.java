package io.reactivex.internal.util;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;

public abstract class g {
    public static String composeMessage(String s) {
        return "It is not allowed to subscribe with a(n) " + s + " multiple times. Please create a fresh instance of " + s + " and subscribe that to the target source instead.";
    }

    public static void reportDoubleSubscription(Class class0) {
        a.onError(new ProtocolViolationException(g.composeMessage(class0.getName())));
    }

    public static boolean setOnce(AtomicReference atomicReference0, b b0, Class class0) {
        N.requireNonNull(b0, "next is null");
        do {
            if(atomicReference0.compareAndSet(null, b0)) {
                return true;
            }
        }
        while(atomicReference0.get() == null);
        b0.dispose();
        if(atomicReference0.get() != DisposableHelper.DISPOSED) {
            g.reportDoubleSubscription(class0);
        }
        return false;
    }

    public static boolean setOnce(AtomicReference atomicReference0, d d0, Class class0) {
        N.requireNonNull(d0, "next is null");
        do {
            if(atomicReference0.compareAndSet(null, d0)) {
                return true;
            }
        }
        while(atomicReference0.get() == null);
        d0.cancel();
        if(atomicReference0.get() != SubscriptionHelper.CANCELLED) {
            g.reportDoubleSubscription(class0);
        }
        return false;
    }

    public static boolean validate(b b0, b b1, Class class0) {
        N.requireNonNull(b1, "next is null");
        if(b0 != null) {
            b1.dispose();
            if(b0 != DisposableHelper.DISPOSED) {
                g.reportDoubleSubscription(class0);
            }
            return false;
        }
        return true;
    }

    public static boolean validate(d d0, d d1, Class class0) {
        N.requireNonNull(d1, "next is null");
        if(d0 != null) {
            d1.cancel();
            if(d0 != SubscriptionHelper.CANCELLED) {
                g.reportDoubleSubscription(class0);
            }
            return false;
        }
        return true;
    }
}

