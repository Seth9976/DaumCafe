package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReferenceArray;
import oe.d;

public final class ArrayCompositeSubscription extends AtomicReferenceArray implements b {
    private static final long serialVersionUID = 0x261D229F8C0B4B20L;

    public ArrayCompositeSubscription(int v) {
        super(v);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.get(0) != SubscriptionHelper.CANCELLED) {
            int v1 = this.length();
            for(int v = 0; v < v1; ++v) {
                d d0 = (d)this.get(v);
                SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
                if(d0 != subscriptionHelper0) {
                    d d1 = (d)this.getAndSet(v, subscriptionHelper0);
                    if(d1 != subscriptionHelper0 && d1 != null) {
                        d1.cancel();
                    }
                }
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get(0) == SubscriptionHelper.CANCELLED;
    }

    public d replaceResource(int v, d d0) {
        d d1;
        do {
            d1 = (d)this.get(v);
            if(d1 == SubscriptionHelper.CANCELLED) {
                if(d0 != null) {
                    d0.cancel();
                }
                return null;
            }
        }
        while(!this.compareAndSet(v, d1, d0));
        return d1;
    }

    public boolean setResource(int v, d d0) {
        d d1;
        do {
            d1 = (d)this.get(v);
            if(d1 == SubscriptionHelper.CANCELLED) {
                if(d0 != null) {
                    d0.cancel();
                }
                return false;
            }
        }
        while(!this.compareAndSet(v, d1, d0));
        if(d1 != null) {
            d1.cancel();
        }
        return true;
    }
}

