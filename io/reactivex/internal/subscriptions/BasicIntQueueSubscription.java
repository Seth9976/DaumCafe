package io.reactivex.internal.subscriptions;

import C7.l;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class BasicIntQueueSubscription extends AtomicInteger implements l {
    private static final long serialVersionUID = 0xA36A0055D1C5E19AL;

    public BasicIntQueueSubscription() {
        super();
    }

    @Override  // C7.l
    public abstract void cancel();

    @Override  // C7.l
    public abstract void clear();

    @Override  // C7.l
    public abstract boolean isEmpty();

    @Override  // C7.l
    public final boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.l
    public final boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.l
    public abstract Object poll();

    @Override  // C7.l
    public abstract void request(long arg1);

    @Override  // C7.l
    public abstract int requestFusion(int arg1);
}

