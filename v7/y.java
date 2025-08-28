package v7;

import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.NotificationLite;

public final class y {
    public final Object a;
    public static final y b;

    static {
        y.b = new y(null);
    }

    public y(Object object0) {
        super();
        this.a = object0;
    }

    public static y createOnComplete() {
        return y.b;
    }

    public static y createOnError(Throwable throwable0) {
        N.requireNonNull(throwable0, "error is null");
        return new y(NotificationLite.error(throwable0));
    }

    public static y createOnNext(Object object0) {
        N.requireNonNull(object0, "value is null");
        return new y(object0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof y ? N.equals(this.a, ((y)object0).a) : false;
    }

    // 去混淆评级： 低(20)
    public Throwable getError() {
        return NotificationLite.isError(this.a) ? NotificationLite.getError(this.a) : null;
    }

    public Object getValue() {
        return this.a == null || NotificationLite.isError(this.a) ? null : this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    public boolean isOnComplete() {
        return this.a == null;
    }

    public boolean isOnError() {
        return NotificationLite.isError(this.a);
    }

    public boolean isOnNext() {
        return this.a != null && !NotificationLite.isError(this.a);
    }

    @Override
    public String toString() {
        Object object0 = this.a;
        if(object0 == null) {
            return "OnCompleteNotification";
        }
        return NotificationLite.isError(object0) ? "OnErrorNotification[" + NotificationLite.getError(object0) + "]" : "OnNextNotification[" + object0 + "]";
    }
}

