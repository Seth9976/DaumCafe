package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.c;
import java.util.Iterator;

abstract class FlowableFromIterable.BaseRangeSubscription extends BasicQueueSubscription {
    volatile boolean cancelled;
    Iterator it;
    boolean once;
    private static final long serialVersionUID = -2252972430506210021L;

    public FlowableFromIterable.BaseRangeSubscription(Iterator iterator0) {
        super();
        this.it = iterator0;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final void cancel() {
        this.cancelled = true;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final void clear() {
        this.it = null;
    }

    public abstract void fastPath();

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final boolean isEmpty() {
        return this.it == null || !this.it.hasNext();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final Object poll() {
        Iterator iterator0 = this.it;
        if(iterator0 == null) {
            return null;
        }
        if(!this.once) {
            this.once = true;
        }
        else if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = this.it.next();
        return N.requireNonNull(object0, "Iterator.next() returned a null value");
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

