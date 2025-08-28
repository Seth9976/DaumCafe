package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import oe.b;
import oe.c;

final class FlowableSamplePublisher.SampleMainEmitLast extends FlowableSamplePublisher.SamplePublisherSubscriber {
    volatile boolean done;
    private static final long serialVersionUID = 0xD5F42546ACF217D7L;
    final AtomicInteger wip;

    public FlowableSamplePublisher.SampleMainEmitLast(c c0, b b0) {
        super(c0, b0);
        this.wip = new AtomicInteger();
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableSamplePublisher$SamplePublisherSubscriber
    public void completion() {
        this.done = true;
        if(this.wip.getAndIncrement() == 0) {
            this.emit();
            this.downstream.onComplete();
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableSamplePublisher$SamplePublisherSubscriber
    public void run() {
        if(this.wip.getAndIncrement() == 0) {
            while(true) {
                boolean z = this.done;
                this.emit();
                if(z) {
                    this.downstream.onComplete();
                    return;
                }
                if(this.wip.decrementAndGet() == 0) {
                    break;
                }
            }
        }
    }
}

