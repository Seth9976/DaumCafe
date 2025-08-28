package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.c;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;

class FlowableReplay.BoundedReplayBuffer extends AtomicReference implements H2 {
    long index;
    private static final long serialVersionUID = 0x2090AEF8EFDE5E9EL;
    int size;
    FlowableReplay.Node tail;

    public FlowableReplay.BoundedReplayBuffer() {
        super();
        FlowableReplay.Node flowableReplay$Node0 = new FlowableReplay.Node(null, 0L);
        this.tail = flowableReplay$Node0;
        this.set(flowableReplay$Node0);
    }

    public final void addLast(FlowableReplay.Node flowableReplay$Node0) {
        this.tail.set(flowableReplay$Node0);
        this.tail = flowableReplay$Node0;
        ++this.size;
    }

    public final void collect(Collection collection0) {
        FlowableReplay.Node flowableReplay$Node0 = this.getHead();
        while(true) {
            flowableReplay$Node0 = (FlowableReplay.Node)flowableReplay$Node0.get();
            if(flowableReplay$Node0 == null) {
                break;
            }
            Object object0 = this.leaveTransform(flowableReplay$Node0.value);
            if(NotificationLite.isComplete(object0) || NotificationLite.isError(object0)) {
                break;
            }
            collection0.add(object0);
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.H2
    public final void complete() {
        long v = this.index + 1L;
        this.index = v;
        this.addLast(new FlowableReplay.Node(this.enterTransform(NotificationLite.complete()), v));
        this.truncateFinal();
    }

    public Object enterTransform(Object object0) {
        return object0;
    }

    @Override  // io.reactivex.internal.operators.flowable.H2
    public final void error(Throwable throwable0) {
        Object object0 = this.enterTransform(NotificationLite.error(throwable0));
        long v = this.index + 1L;
        this.index = v;
        this.addLast(new FlowableReplay.Node(object0, v));
        this.truncateFinal();
    }

    public FlowableReplay.Node getHead() {
        return (FlowableReplay.Node)this.get();
    }

    public boolean hasCompleted() {
        Object object0 = this.tail.value;
        return object0 != null && NotificationLite.isComplete(this.leaveTransform(object0));
    }

    public boolean hasError() {
        Object object0 = this.tail.value;
        return object0 != null && NotificationLite.isError(this.leaveTransform(object0));
    }

    public Object leaveTransform(Object object0) {
        return object0;
    }

    @Override  // io.reactivex.internal.operators.flowable.H2
    public final void next(Object object0) {
        long v = this.index + 1L;
        this.index = v;
        this.addLast(new FlowableReplay.Node(this.enterTransform(object0), v));
        this.truncate();
    }

    public final void removeFirst() {
        FlowableReplay.Node flowableReplay$Node0 = (FlowableReplay.Node)((FlowableReplay.Node)this.get()).get();
        if(flowableReplay$Node0 == null) {
            throw new IllegalStateException("Empty list!");
        }
        --this.size;
        this.setFirst(flowableReplay$Node0);
    }

    public final void removeSome(int v) {
        FlowableReplay.Node flowableReplay$Node0 = (FlowableReplay.Node)this.get();
        while(v > 0) {
            flowableReplay$Node0 = (FlowableReplay.Node)flowableReplay$Node0.get();
            --v;
            --this.size;
        }
        this.setFirst(flowableReplay$Node0);
        FlowableReplay.Node flowableReplay$Node1 = (FlowableReplay.Node)this.get();
        if(flowableReplay$Node1.get() == null) {
            this.tail = flowableReplay$Node1;
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.H2
    public final void replay(FlowableReplay.InnerSubscription flowableReplay$InnerSubscription0) {
        __monitor_enter(flowableReplay$InnerSubscription0);
        if(flowableReplay$InnerSubscription0.emitting) {
            flowableReplay$InnerSubscription0.missed = true;
            __monitor_exit(flowableReplay$InnerSubscription0);
            return;
        }
        flowableReplay$InnerSubscription0.emitting = true;
        __monitor_exit(flowableReplay$InnerSubscription0);
        while(true) {
            if(flowableReplay$InnerSubscription0.isDisposed()) {
                flowableReplay$InnerSubscription0.index = null;
                return;
            }
            long v = flowableReplay$InnerSubscription0.get();
            boolean z = Long.compare(v, 0x7FFFFFFFFFFFFFFFL) == 0;
            FlowableReplay.Node flowableReplay$Node0 = (FlowableReplay.Node)flowableReplay$InnerSubscription0.index();
            if(flowableReplay$Node0 == null) {
                flowableReplay$Node0 = this.getHead();
                flowableReplay$InnerSubscription0.index = flowableReplay$Node0;
                c.add(flowableReplay$InnerSubscription0.totalRequested, flowableReplay$Node0.index);
            }
            long v1 = 0L;
            while(v != 0L) {
                FlowableReplay.Node flowableReplay$Node1 = (FlowableReplay.Node)flowableReplay$Node0.get();
                if(flowableReplay$Node1 == null) {
                    break;
                }
                Object object0 = this.leaveTransform(flowableReplay$Node1.value);
                try {
                    if(NotificationLite.accept(object0, flowableReplay$InnerSubscription0.child)) {
                        flowableReplay$InnerSubscription0.index = null;
                        return;
                    }
                }
                catch(Throwable throwable0) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable0);
                    flowableReplay$InnerSubscription0.index = null;
                    flowableReplay$InnerSubscription0.dispose();
                    if(!NotificationLite.isError(object0) && !NotificationLite.isComplete(object0)) {
                        flowableReplay$InnerSubscription0.child.onError(throwable0);
                    }
                    return;
                }
                ++v1;
                --v;
                if(flowableReplay$InnerSubscription0.isDisposed()) {
                    flowableReplay$InnerSubscription0.index = null;
                    return;
                }
                flowableReplay$Node0 = flowableReplay$Node1;
            }
            if(v1 != 0L) {
                flowableReplay$InnerSubscription0.index = flowableReplay$Node0;
                if(!z) {
                    flowableReplay$InnerSubscription0.produced(v1);
                }
            }
            __monitor_enter(flowableReplay$InnerSubscription0);
            if(!flowableReplay$InnerSubscription0.missed) {
                flowableReplay$InnerSubscription0.emitting = false;
                __monitor_exit(flowableReplay$InnerSubscription0);
                return;
            }
            flowableReplay$InnerSubscription0.missed = false;
            __monitor_exit(flowableReplay$InnerSubscription0);
        }
    }

    public final void setFirst(FlowableReplay.Node flowableReplay$Node0) {
        this.set(flowableReplay$Node0);
    }

    public final void trimHead() {
        FlowableReplay.Node flowableReplay$Node0 = (FlowableReplay.Node)this.get();
        if(flowableReplay$Node0.value != null) {
            FlowableReplay.Node flowableReplay$Node1 = new FlowableReplay.Node(null, 0L);
            flowableReplay$Node1.lazySet(flowableReplay$Node0.get());
            this.set(flowableReplay$Node1);
        }
    }

    public void truncate() {
    }

    public void truncateFinal() {
        this.trimHead();
    }
}

