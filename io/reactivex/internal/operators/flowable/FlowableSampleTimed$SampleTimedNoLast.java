package io.reactivex.internal.operators.flowable;

import java.util.concurrent.TimeUnit;
import oe.c;
import v7.M;

final class FlowableSampleTimed.SampleTimedNoLast extends FlowableSampleTimed.SampleTimedSubscriber {
    private static final long serialVersionUID = 0x9CE9A3CC07000B6DL;

    public FlowableSampleTimed.SampleTimedNoLast(c c0, long v, TimeUnit timeUnit0, M m0) {
        super(c0, v, timeUnit0, m0);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableSampleTimed$SampleTimedSubscriber
    public void complete() {
        this.downstream.onComplete();
    }

    @Override
    public void run() {
        this.emit();
    }
}

