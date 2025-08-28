package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.c;

abstract class FlowableFromArray.BaseArraySubscription extends BasicQueueSubscription {
    final Object[] array;
    volatile boolean cancelled;
    int index;
    private static final long serialVersionUID = -2252972430506210021L;

    public FlowableFromArray.BaseArraySubscription(Object[] arr_object) {
        super();
        this.array = arr_object;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final void cancel() {
        this.cancelled = true;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final void clear() {
        this.index = this.array.length;
    }

    public abstract void fastPath();

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final boolean isEmpty() {
        return this.index == this.array.length;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicQueueSubscription
    public final Object poll() {
        int v = this.index;
        Object[] arr_object = this.array;
        if(v == arr_object.length) {
            return null;
        }
        this.index = v + 1;
        return N.requireNonNull(arr_object[v], "array element is null");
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

