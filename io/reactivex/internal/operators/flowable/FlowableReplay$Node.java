package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicReference;

final class FlowableReplay.Node extends AtomicReference {
    final long index;
    private static final long serialVersionUID = 0x367AC732FAB94EAL;
    final Object value;

    public FlowableReplay.Node(Object object0, long v) {
        super();
        this.value = object0;
        this.index = v;
    }
}

