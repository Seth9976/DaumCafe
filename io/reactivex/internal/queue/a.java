package io.reactivex.internal.queue;

import C7.n;
import java.util.concurrent.atomic.AtomicReference;

public final class a implements n {
    public final AtomicReference b;
    public final AtomicReference c;

    public a() {
        super();
        AtomicReference atomicReference0 = new AtomicReference();
        this.b = atomicReference0;
        AtomicReference atomicReference1 = new AtomicReference();
        this.c = atomicReference1;
        MpscLinkedQueue.LinkedQueueNode mpscLinkedQueue$LinkedQueueNode0 = new MpscLinkedQueue.LinkedQueueNode();
        atomicReference1.lazySet(mpscLinkedQueue$LinkedQueueNode0);
        MpscLinkedQueue.LinkedQueueNode mpscLinkedQueue$LinkedQueueNode1 = (MpscLinkedQueue.LinkedQueueNode)atomicReference0.getAndSet(mpscLinkedQueue$LinkedQueueNode0);
    }

    @Override  // C7.n
    public void clear() {
        while(this.poll() != null && !this.isEmpty()) {
        }
    }

    @Override  // C7.n
    public boolean isEmpty() {
        return ((MpscLinkedQueue.LinkedQueueNode)this.c.get()) == ((MpscLinkedQueue.LinkedQueueNode)this.b.get());
    }

    @Override  // C7.n
    public boolean offer(Object object0) {
        if(object0 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        MpscLinkedQueue.LinkedQueueNode mpscLinkedQueue$LinkedQueueNode0 = new MpscLinkedQueue.LinkedQueueNode(object0);
        ((MpscLinkedQueue.LinkedQueueNode)this.b.getAndSet(mpscLinkedQueue$LinkedQueueNode0)).soNext(mpscLinkedQueue$LinkedQueueNode0);
        return true;
    }

    @Override  // C7.n
    public boolean offer(Object object0, Object object1) {
        this.offer(object0);
        this.offer(object1);
        return true;
    }

    @Override  // C7.n
    public Object poll() {
        MpscLinkedQueue.LinkedQueueNode mpscLinkedQueue$LinkedQueueNode2;
        AtomicReference atomicReference0 = this.c;
        MpscLinkedQueue.LinkedQueueNode mpscLinkedQueue$LinkedQueueNode0 = (MpscLinkedQueue.LinkedQueueNode)atomicReference0.get();
        MpscLinkedQueue.LinkedQueueNode mpscLinkedQueue$LinkedQueueNode1 = mpscLinkedQueue$LinkedQueueNode0.lvNext();
        if(mpscLinkedQueue$LinkedQueueNode1 != null) {
            Object object0 = mpscLinkedQueue$LinkedQueueNode1.getAndNullValue();
            atomicReference0.lazySet(mpscLinkedQueue$LinkedQueueNode1);
            return object0;
        }
        if(mpscLinkedQueue$LinkedQueueNode0 != ((MpscLinkedQueue.LinkedQueueNode)this.b.get())) {
            do {
                mpscLinkedQueue$LinkedQueueNode2 = mpscLinkedQueue$LinkedQueueNode0.lvNext();
            }
            while(mpscLinkedQueue$LinkedQueueNode2 == null);
            Object object1 = mpscLinkedQueue$LinkedQueueNode2.getAndNullValue();
            atomicReference0.lazySet(mpscLinkedQueue$LinkedQueueNode2);
            return object1;
        }
        return null;
    }
}

