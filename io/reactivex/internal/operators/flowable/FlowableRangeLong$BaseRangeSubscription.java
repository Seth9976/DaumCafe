package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.c;

abstract class FlowableRangeLong.BaseRangeSubscription extends BasicQueueSubscription {
    volatile boolean cancelled;
    final long end;
    long index;
    private static final long serialVersionUID = -2252972430506210021L;

    public FlowableRangeLong.BaseRangeSubscription(long v, long v1) {
        super();
        this.index = v;
        this.end = v1;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final void cancel() {
        this.cancelled = true;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final void clear() {
        this.index = this.end;
    }

    public abstract void fastPath();

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final boolean isEmpty() {
        return this.index == this.end;
    }

    public final Long poll() {
        long v = this.index;
        if(v == this.end) {
            return null;
        }
        this.index = v + 1L;
        return v;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public Object poll() {
        return this.poll();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final void request(long v) {
        if(SubscriptionHelper.validate(v) && c.add(this, v) == 0L) {
            if(v == 0x7FFFFFFFFFFFFFFFL) {
                this.fastPath();
                return;
            }
            this.slowPath(v);
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final int requestFusion(int v) {
        return v & 1;
    }

    public abstract void slowPath(long arg1);
}

