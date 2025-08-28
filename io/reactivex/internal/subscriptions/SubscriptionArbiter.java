package io.reactivex.internal.subscriptions;

import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.c;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;

public class SubscriptionArbiter extends AtomicInteger implements d {
    d actual;
    final boolean cancelOnReplace;
    volatile boolean cancelled;
    final AtomicLong missedProduced;
    final AtomicLong missedRequested;
    final AtomicReference missedSubscription;
    long requested;
    private static final long serialVersionUID = 0xE19D4040B4A4ED02L;
    protected boolean unbounded;

    public SubscriptionArbiter(boolean z) {
        super();
        this.cancelOnReplace = z;
        this.missedSubscription = new AtomicReference();
        this.missedRequested = new AtomicLong();
        this.missedProduced = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.drain();
        }
    }

    public final void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        this.drainLoop();
    }

    public final void drainLoop() {
        int v = 1;
        long v1 = 0L;
        d d0 = null;
        do {
            d d1 = (d)this.missedSubscription.get();
            if(d1 != null) {
                d1 = (d)this.missedSubscription.getAndSet(null);
            }
            long v2 = this.missedRequested.get();
            if(v2 != 0L) {
                v2 = this.missedRequested.getAndSet(0L);
            }
            long v3 = this.missedProduced.get();
            if(v3 != 0L) {
                v3 = this.missedProduced.getAndSet(0L);
            }
            d d2 = this.actual;
            if(this.cancelled) {
                if(d2 != null) {
                    d2.cancel();
                    this.actual = null;
                }
                if(d1 != null) {
                    d1.cancel();
                }
            }
            else {
                long v4 = this.requested;
                if(v4 != 0x7FFFFFFFFFFFFFFFL) {
                    v4 = c.addCap(v4, v2);
                    if(v4 != 0x7FFFFFFFFFFFFFFFL) {
                        v4 -= v3;
                        if(v4 < 0L) {
                            SubscriptionHelper.reportMoreProduced(v4);
                            v4 = 0L;
                        }
                    }
                    this.requested = v4;
                }
                if(d1 != null) {
                    if(d2 != null && this.cancelOnReplace) {
                        d2.cancel();
                    }
                    this.actual = d1;
                    if(v4 != 0L) {
                        v1 = c.addCap(v1, v4);
                        d0 = d1;
                    }
                }
                else if(d2 != null && v2 != 0L) {
                    v1 = c.addCap(v1, v2);
                    d0 = d2;
                }
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
        if(v1 != 0L) {
            d0.request(v1);
        }
    }

    public final boolean isCancelled() {
        return this.cancelled;
    }

    public final boolean isUnbounded() {
        return this.unbounded;
    }

    public final void produced(long v) {
        if(this.unbounded) {
            return;
        }
        if(this.get() == 0 && this.compareAndSet(0, 1)) {
            long v1 = this.requested;
            if(v1 != 0x7FFFFFFFFFFFFFFFL) {
                long v2 = v1 - v;
                if(v2 < 0L) {
                    SubscriptionHelper.reportMoreProduced(v2);
                    v2 = 0L;
                }
                this.requested = v2;
            }
            if(this.decrementAndGet() == 0) {
                return;
            }
            this.drainLoop();
            return;
        }
        c.add(this.missedProduced, v);
        this.drain();
    }

    @Override  // oe.d
    public final void request(long v) {
        if(!SubscriptionHelper.validate(v) || this.unbounded) {
            return;
        }
        if(this.get() == 0 && this.compareAndSet(0, 1)) {
            long v1 = this.requested;
            if(v1 != 0x7FFFFFFFFFFFFFFFL) {
                long v2 = c.addCap(v1, v);
                this.requested = v2;
                if(v2 == 0x7FFFFFFFFFFFFFFFL) {
                    this.unbounded = true;
                }
            }
            d d0 = this.actual;
            if(this.decrementAndGet() != 0) {
                this.drainLoop();
            }
            if(d0 != null) {
                d0.request(v);
            }
            return;
        }
        c.add(this.missedRequested, v);
        this.drain();
    }

    public final void setSubscription(d d0) {
        if(this.cancelled) {
            d0.cancel();
            return;
        }
        N.requireNonNull(d0, "s is null");
        if(this.get() == 0 && this.compareAndSet(0, 1)) {
            d d1 = this.actual;
            if(d1 != null && this.cancelOnReplace) {
                d1.cancel();
            }
            this.actual = d0;
            long v = this.requested;
            if(this.decrementAndGet() != 0) {
                this.drainLoop();
            }
            if(v != 0L) {
                d0.request(v);
            }
            return;
        }
        d d2 = (d)this.missedSubscription.getAndSet(d0);
        if(d2 != null && this.cancelOnReplace) {
            d2.cancel();
        }
        this.drain();
    }
}

