package io.reactivex.internal.operators.flowable;

import G7.k;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.TimeUnit;
import v7.M;

final class FlowableReplay.SizeAndTimeBoundReplayBuffer extends FlowableReplay.BoundedReplayBuffer {
    final int limit;
    final long maxAge;
    final M scheduler;
    private static final long serialVersionUID = 0x2FFD21F3BEA38AACL;
    final TimeUnit unit;

    public FlowableReplay.SizeAndTimeBoundReplayBuffer(int v, long v1, TimeUnit timeUnit0, M m0) {
        super();
        this.scheduler = m0;
        this.limit = v;
        this.maxAge = v1;
        this.unit = timeUnit0;
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
    public Object enterTransform(Object object0) {
        return new k(object0, this.scheduler.now(this.unit), this.unit);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
    public FlowableReplay.Node getHead() {
        FlowableReplay.Node flowableReplay$Node2;
        long v = this.scheduler.now(this.unit) - this.maxAge;
        FlowableReplay.Node flowableReplay$Node0 = (FlowableReplay.Node)this.get();
        for(FlowableReplay.Node flowableReplay$Node1 = (FlowableReplay.Node)flowableReplay$Node0.get(); true; flowableReplay$Node1 = (FlowableReplay.Node)flowableReplay$Node0.get()) {
            flowableReplay$Node2 = flowableReplay$Node0;
            flowableReplay$Node0 = flowableReplay$Node1;
            if(flowableReplay$Node0 == null) {
                break;
            }
            k k0 = (k)flowableReplay$Node0.value;
            if(NotificationLite.isComplete(k0.value()) || NotificationLite.isError(k0.value()) || k0.time() > v) {
                break;
            }
        }
        return flowableReplay$Node2;
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
    public Object leaveTransform(Object object0) {
        return ((k)object0).value();
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
    public void truncate() {
        FlowableReplay.Node flowableReplay$Node2;
        long v = this.scheduler.now(this.unit) - this.maxAge;
        FlowableReplay.Node flowableReplay$Node0 = (FlowableReplay.Node)this.get();
        FlowableReplay.Node flowableReplay$Node1 = (FlowableReplay.Node)flowableReplay$Node0.get();
        int v1 = 0;
        while(true) {
            flowableReplay$Node2 = flowableReplay$Node0;
            flowableReplay$Node0 = flowableReplay$Node1;
            if(flowableReplay$Node0 == null) {
                break;
            }
            int v2 = this.size;
            if(v2 > this.limit && v2 > 1) {
                ++v1;
                this.size = v2 - 1;
            }
            else {
                if(((k)flowableReplay$Node0.value).time() > v) {
                    break;
                }
                ++v1;
                --this.size;
            }
            flowableReplay$Node1 = (FlowableReplay.Node)flowableReplay$Node0.get();
        }
        if(v1 != 0) {
            this.setFirst(flowableReplay$Node2);
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
    public void truncateFinal() {
        FlowableReplay.Node flowableReplay$Node2;
        long v = this.scheduler.now(this.unit) - this.maxAge;
        FlowableReplay.Node flowableReplay$Node0 = (FlowableReplay.Node)this.get();
        FlowableReplay.Node flowableReplay$Node1 = (FlowableReplay.Node)flowableReplay$Node0.get();
        int v1 = 0;
        while(true) {
            flowableReplay$Node2 = flowableReplay$Node0;
            flowableReplay$Node0 = flowableReplay$Node1;
            if(flowableReplay$Node0 == null || this.size <= 1 || ((k)flowableReplay$Node0.value).time() > v) {
                break;
            }
            ++v1;
            --this.size;
            flowableReplay$Node1 = (FlowableReplay.Node)flowableReplay$Node0.get();
        }
        if(v1 != 0) {
            this.setFirst(flowableReplay$Node2);
        }
    }
}

