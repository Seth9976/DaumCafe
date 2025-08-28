package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicBoolean;
import oe.d;

public final class BooleanSubscription extends AtomicBoolean implements d {
    private static final long serialVersionUID = 0x8F346646FB76D0AAL;

    public BooleanSubscription() {
        super();
    }

    @Override  // oe.d
    public void cancel() {
        this.lazySet(true);
    }

    public boolean isCancelled() {
        return this.get();
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.validate(v);
    }

    @Override
    public String toString() {
        return "BooleanSubscription(cancelled=" + this.get() + ")";
    }
}

