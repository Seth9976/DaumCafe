package io.reactivex.internal.operators.flowable;

import oe.b;
import oe.c;

final class FlowableSamplePublisher.SampleMainNoLast extends FlowableSamplePublisher.SamplePublisherSubscriber {
    private static final long serialVersionUID = 0xD5F42546ACF217D7L;

    public FlowableSamplePublisher.SampleMainNoLast(c c0, b b0) {
        super(c0, b0);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableSamplePublisher$SamplePublisherSubscriber
    public void completion() {
        this.downstream.onComplete();
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableSamplePublisher$SamplePublisherSubscriber
    public void run() {
        this.emit();
    }
}

