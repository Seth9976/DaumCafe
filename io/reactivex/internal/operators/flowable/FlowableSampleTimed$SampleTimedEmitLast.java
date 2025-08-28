package io.reactivex.internal.operators.flowable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import oe.c;
import v7.M;

final class FlowableSampleTimed.SampleTimedEmitLast extends FlowableSampleTimed.SampleTimedSubscriber {
    private static final long serialVersionUID = 0x9CE9A3CC07000B6DL;
    final AtomicInteger wip;

    public FlowableSampleTimed.SampleTimedEmitLast(c c0, long v, TimeUnit timeUnit0, M m0) {
        super(c0, v, timeUnit0, m0);
        this.wip = new AtomicInteger(1);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableSampleTimed$SampleTimedSubscriber
    public void complete() {
        this.emit();
        if(this.wip.decrementAndGet() == 0) {
            this.downstream.onComplete();
        }
    }

    @Override
    public void run() {
        if(this.wip.incrementAndGet() == 2) {
            this.emit();
            if(this.wip.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }
    }
}

