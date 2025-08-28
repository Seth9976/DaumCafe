package io.reactivex.processors;

import java.util.concurrent.atomic.AtomicReference;

final class ReplayProcessor.TimedNode extends AtomicReference {
    private static final long serialVersionUID = 0x58E06200F2EDB94CL;
    final long time;
    final Object value;

    public ReplayProcessor.TimedNode(Object object0, long v) {
        super();
        this.value = object0;
        this.time = v;
    }
}

