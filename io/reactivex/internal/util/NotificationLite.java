package io.reactivex.internal.util;

import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import java.io.Serializable;
import oe.c;
import oe.d;
import v7.H;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class NotificationLite extends Enum {
    static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID = 0x98287FF0AE920499L;
        final b upstream;

        public DisposableNotification(b b0) {
            super();
            this.upstream = b0;
        }

        @Override
        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + "]";
        }
    }

    static final class ErrorNotification implements Serializable {
        final Throwable e;
        private static final long serialVersionUID = 0x866E4D1B357005EBL;

        public ErrorNotification(Throwable throwable0) {
            super();
            this.e = throwable0;
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return object0 instanceof ErrorNotification ? N.equals(this.e, ((ErrorNotification)object0).e) : false;
        }

        @Override
        public int hashCode() {
            return this.e.hashCode();
        }

        @Override
        public String toString() {
            return "NotificationLite.Error[" + this.e + "]";
        }
    }

    static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID = 0xEDA665CD3096197CL;
        final d upstream;

        public SubscriptionNotification(d d0) {
            super();
            this.upstream = d0;
        }

        @Override
        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + "]";
        }
    }

    private static final NotificationLite[] $VALUES;
    public static final enum NotificationLite COMPLETE;

    static {
        NotificationLite.COMPLETE = new NotificationLite("COMPLETE", 0);
        NotificationLite.$VALUES = new NotificationLite[]{NotificationLite.COMPLETE};
    }

    private NotificationLite(String s, int v) {
        super(s, v);
    }

    public static boolean accept(Object object0, c c0) {
        if(object0 == NotificationLite.COMPLETE) {
            c0.onComplete();
            return true;
        }
        if(object0 instanceof ErrorNotification) {
            c0.onError(((ErrorNotification)object0).e);
            return true;
        }
        c0.onNext(object0);
        return false;
    }

    public static boolean accept(Object object0, H h0) {
        if(object0 == NotificationLite.COMPLETE) {
            h0.onComplete();
            return true;
        }
        if(object0 instanceof ErrorNotification) {
            h0.onError(((ErrorNotification)object0).e);
            return true;
        }
        h0.onNext(object0);
        return false;
    }

    public static boolean acceptFull(Object object0, c c0) {
        if(object0 == NotificationLite.COMPLETE) {
            c0.onComplete();
            return true;
        }
        if(object0 instanceof ErrorNotification) {
            c0.onError(((ErrorNotification)object0).e);
            return true;
        }
        if(object0 instanceof SubscriptionNotification) {
            c0.onSubscribe(((SubscriptionNotification)object0).upstream);
            return false;
        }
        c0.onNext(object0);
        return false;
    }

    public static boolean acceptFull(Object object0, H h0) {
        if(object0 == NotificationLite.COMPLETE) {
            h0.onComplete();
            return true;
        }
        if(object0 instanceof ErrorNotification) {
            h0.onError(((ErrorNotification)object0).e);
            return true;
        }
        if(object0 instanceof DisposableNotification) {
            h0.onSubscribe(((DisposableNotification)object0).upstream);
            return false;
        }
        h0.onNext(object0);
        return false;
    }

    public static Object complete() {
        return NotificationLite.COMPLETE;
    }

    public static Object disposable(b b0) {
        return new DisposableNotification(b0);
    }

    public static Object error(Throwable throwable0) {
        return new ErrorNotification(throwable0);
    }

    public static b getDisposable(Object object0) {
        return ((DisposableNotification)object0).upstream;
    }

    public static Throwable getError(Object object0) {
        return ((ErrorNotification)object0).e;
    }

    public static d getSubscription(Object object0) {
        return ((SubscriptionNotification)object0).upstream;
    }

    public static Object getValue(Object object0) [...] // Inlined contents

    public static boolean isComplete(Object object0) {
        return object0 == NotificationLite.COMPLETE;
    }

    public static boolean isDisposable(Object object0) {
        return object0 instanceof DisposableNotification;
    }

    public static boolean isError(Object object0) {
        return object0 instanceof ErrorNotification;
    }

    public static boolean isSubscription(Object object0) {
        return object0 instanceof SubscriptionNotification;
    }

    public static Object next(Object object0) [...] // Inlined contents

    public static Object subscription(d d0) {
        return new SubscriptionNotification(d0);
    }

    @Override
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static NotificationLite valueOf(String s) {
        return (NotificationLite)Enum.valueOf(NotificationLite.class, s);
    }

    public static NotificationLite[] values() {
        return (NotificationLite[])NotificationLite.$VALUES.clone();
    }
}

