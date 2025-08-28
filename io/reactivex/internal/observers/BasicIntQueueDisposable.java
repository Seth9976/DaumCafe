package io.reactivex.internal.observers;

import C7.j;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class BasicIntQueueDisposable extends AtomicInteger implements j {
    private static final long serialVersionUID = -1001730202384742097L;

    public BasicIntQueueDisposable() {
        super();
    }

    @Override  // C7.j
    public abstract void clear();

    @Override  // C7.j
    public abstract void dispose();

    @Override  // C7.j
    public abstract boolean isDisposed();

    @Override  // C7.j
    public abstract boolean isEmpty();

    @Override  // C7.j
    public final boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override  // C7.j
    public final boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override  // C7.j
    public abstract Object poll();

    @Override  // C7.j
    public abstract int requestFusion(int arg1);
}

