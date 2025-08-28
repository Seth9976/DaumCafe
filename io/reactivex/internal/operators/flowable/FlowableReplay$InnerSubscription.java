package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;

final class FlowableReplay.InnerSubscription extends AtomicLong implements b, d {
    static final long CANCELLED = 0x8000000000000000L;
    final c child;
    boolean emitting;
    Object index;
    boolean missed;
    final FlowableReplay.ReplaySubscriber parent;
    private static final long serialVersionUID = 0xC23093C4D18F2746L;
    final AtomicLong totalRequested;

    public FlowableReplay.InnerSubscription(FlowableReplay.ReplaySubscriber flowableReplay$ReplaySubscriber0, c c0) {
        super();
        this.parent = flowableReplay$ReplaySubscriber0;
        this.child = c0;
        this.totalRequested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        this.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.getAndSet(0x8000000000000000L) != 0x8000000000000000L) {
            this.parent.remove(this);
            this.parent.manageRequests();
            this.index = null;
        }
    }

    public Object index() {
        return this.index;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == 0x8000000000000000L;
    }

    public long produced(long v) {
        return io.reactivex.internal.util.c.producedCancel(this, v);
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v) && io.reactivex.internal.util.c.addCancel(this, v) != 0x8000000000000000L) {
            io.reactivex.internal.util.c.add(this.totalRequested, v);
            this.parent.manageRequests();
            this.parent.buffer.replay(this);
        }
    }
}

