package io.reactivex.processors;

import java.util.concurrent.atomic.AtomicReference;

final class ReplayProcessor.Node extends AtomicReference {
    private static final long serialVersionUID = 0x58E06200F2EDB94CL;
    final Object value;

    public ReplayProcessor.Node(Object object0) {
        super();
        this.value = object0;
    }
}

