package io.reactivex.internal.queue;

import java.util.concurrent.atomic.AtomicReference;

final class MpscLinkedQueue.LinkedQueueNode extends AtomicReference {
    private static final long serialVersionUID = 2404266111789071508L;
    private Object value;

    public MpscLinkedQueue.LinkedQueueNode() {
        super();
    }

    public MpscLinkedQueue.LinkedQueueNode(Object object0) {
        super();
        this.spValue(object0);
    }

    public Object getAndNullValue() {
        this.spValue(null);
        return this.lpValue();
    }

    public Object lpValue() {
        return this.value;
    }

    public MpscLinkedQueue.LinkedQueueNode lvNext() {
        return (MpscLinkedQueue.LinkedQueueNode)this.get();
    }

    public void soNext(MpscLinkedQueue.LinkedQueueNode mpscLinkedQueue$LinkedQueueNode0) {
        this.lazySet(mpscLinkedQueue$LinkedQueueNode0);
    }

    public void spValue(Object object0) {
        this.value = object0;
    }
}

