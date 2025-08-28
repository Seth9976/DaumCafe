package io.reactivex.internal.subscriptions;

import B.e;
import F7.a;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.c;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class SubscriptionHelper extends Enum implements d {
    private static final SubscriptionHelper[] $VALUES;
    public static final enum SubscriptionHelper CANCELLED;

    static {
        SubscriptionHelper.CANCELLED = new SubscriptionHelper("CANCELLED", 0);
        SubscriptionHelper.$VALUES = new SubscriptionHelper[]{SubscriptionHelper.CANCELLED};
    }

    private SubscriptionHelper(String s, int v) {
        super(s, v);
    }

    public static boolean cancel(AtomicReference atomicReference0) {
        d d0 = (d)atomicReference0.get();
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(d0 != subscriptionHelper0) {
            d d1 = (d)atomicReference0.getAndSet(subscriptionHelper0);
            if(d1 != subscriptionHelper0) {
                if(d1 != null) {
                    d1.cancel();
                }
                return true;
            }
        }
        return false;
    }

    @Override  // oe.d
    public void cancel() {
    }

    public static void deferredRequest(AtomicReference atomicReference0, AtomicLong atomicLong0, long v) {
        d d0 = (d)atomicReference0.get();
        if(d0 != null) {
            d0.request(v);
            return;
        }
        if(SubscriptionHelper.validate(v)) {
            c.add(atomicLong0, v);
            d d1 = (d)atomicReference0.get();
            if(d1 != null) {
                long v1 = atomicLong0.getAndSet(0L);
                if(v1 != 0L) {
                    d1.request(v1);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference atomicReference0, AtomicLong atomicLong0, d d0) {
        if(SubscriptionHelper.setOnce(atomicReference0, d0)) {
            long v = atomicLong0.getAndSet(0L);
            if(v != 0L) {
                d0.request(v);
            }
            return true;
        }
        return false;
    }

    public static boolean replace(AtomicReference atomicReference0, d d0) {
        while(true) {
            d d1 = (d)atomicReference0.get();
            if(d1 == SubscriptionHelper.CANCELLED) {
                if(d0 != null) {
                    d0.cancel();
                }
                return false;
            }
            do {
                if(atomicReference0.compareAndSet(d1, d0)) {
                    return true;
                }
            }
            while(atomicReference0.get() == d1);
        }
    }

    public static void reportMoreProduced(long v) {
        a.onError(new ProtocolViolationException(e.m(v, "More produced than requested: ")));
    }

    public static void reportSubscriptionSet() {
        a.onError(new ProtocolViolationException("Subscription already set!"));
    }

    @Override  // oe.d
    public void request(long v) {
    }

    public static boolean set(AtomicReference atomicReference0, d d0) {
        while(true) {
            d d1 = (d)atomicReference0.get();
            if(d1 == SubscriptionHelper.CANCELLED) {
                if(d0 != null) {
                    d0.cancel();
                }
                return false;
            }
            do {
                if(atomicReference0.compareAndSet(d1, d0)) {
                    if(d1 != null) {
                        d1.cancel();
                    }
                    return true;
                }
            }
            while(atomicReference0.get() == d1);
        }
    }

    public static boolean setOnce(AtomicReference atomicReference0, d d0) {
        N.requireNonNull(d0, "s is null");
        do {
            if(atomicReference0.compareAndSet(null, d0)) {
                return true;
            }
        }
        while(atomicReference0.get() == null);
        d0.cancel();
        if(atomicReference0.get() != SubscriptionHelper.CANCELLED) {
            SubscriptionHelper.reportSubscriptionSet();
        }
        return false;
    }

    public static boolean setOnce(AtomicReference atomicReference0, d d0, long v) {
        if(SubscriptionHelper.setOnce(atomicReference0, d0)) {
            d0.request(v);
            return true;
        }
        return false;
    }

    public static boolean validate(long v) {
        if(v <= 0L) {
            a.onError(new IllegalArgumentException(e.m(v, "n > 0 required but it was ")));
            return false;
        }
        return true;
    }

    public static boolean validate(d d0, d d1) {
        if(d1 == null) {
            a.onError(new NullPointerException("next is null"));
            return false;
        }
        if(d0 != null) {
            d1.cancel();
            SubscriptionHelper.reportSubscriptionSet();
            return false;
        }
        return true;
    }

    public static SubscriptionHelper valueOf(String s) {
        return (SubscriptionHelper)Enum.valueOf(SubscriptionHelper.class, s);
    }

    public static SubscriptionHelper[] values() {
        return (SubscriptionHelper[])SubscriptionHelper.$VALUES.clone();
    }
}

