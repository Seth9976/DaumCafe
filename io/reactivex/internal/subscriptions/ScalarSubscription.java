package io.reactivex.internal.subscriptions;

import C7.l;
import java.util.concurrent.atomic.AtomicInteger;
import oe.c;

public final class ScalarSubscription extends AtomicInteger implements l {
    static final int CANCELLED = 2;
    static final int NO_REQUEST = 0;
    static final int REQUESTED = 1;
    private static final long serialVersionUID = -3830916580126663321L;
    final c subscriber;
    final Object value;

    public ScalarSubscription(c c0, Object object0) {
        super();
        this.subscriber = c0;
        this.value = object0;
    }

    @Override  // C7.l
    public void cancel() {
        this.lazySet(2);
    }

    @Override  // C7.l
    public void clear() {
        this.lazySet(1);
    }

    public boolean isCancelled() {
        return this.get() == 2;
    }

    @Override  // C7.l
    public boolean isEmpty() {
        return this.get() != 0;
    }

    @Override  // C7.l
    public boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.l
    public boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.l
    public Object poll() {
        if(this.get() == 0) {
            this.lazySet(1);
            return this.value;
        }
        return null;
    }

    @Override  // C7.l
    public void request(long v) {
        if(!SubscriptionHelper.validate(v)) {
            return;
        }
        if(this.compareAndSet(0, 1)) {
            c c0 = this.subscriber;
            c0.onNext(this.value);
            if(this.get() != 2) {
                c0.onComplete();
            }
        }
    }

    @Override  // C7.l
    public int requestFusion(int v) {
        return v & 1;
    }
}

