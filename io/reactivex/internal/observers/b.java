package io.reactivex.internal.observers;

import C7.j;

public abstract class b implements j {
    public b() {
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

