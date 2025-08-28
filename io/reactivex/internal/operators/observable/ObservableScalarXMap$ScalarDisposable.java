package io.reactivex.internal.operators.observable;

import C7.j;
import java.util.concurrent.atomic.AtomicInteger;
import v7.H;

public final class ObservableScalarXMap.ScalarDisposable extends AtomicInteger implements j, Runnable {
    static final int FUSED = 1;
    static final int ON_COMPLETE = 3;
    static final int ON_NEXT = 2;
    static final int START = 0;
    final H observer;
    private static final long serialVersionUID = 3880992722410194083L;
    final Object value;

    public ObservableScalarXMap.ScalarDisposable(H h0, Object object0) {
        super();
        this.observer = h0;
        this.value = object0;
    }

    @Override  // C7.j
    public void clear() {
        this.lazySet(3);
    }

    @Override  // C7.j
    public void dispose() {
        this.set(3);
    }

    @Override  // C7.j
    public boolean isDisposed() {
        return this.get() == 3;
    }

    @Override  // C7.j
    public boolean isEmpty() {
        return this.get() != 1;
    }

    @Override  // C7.j
    public boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.j
    public boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.j
    public Object poll() {
        if(this.get() == 1) {
            this.lazySet(3);
            return this.value;
        }
        return null;
    }

    @Override  // C7.j
    public int requestFusion(int v) {
        if((v & 1) != 0) {
            this.lazySet(1);
            return 1;
        }
        return 0;
    }

    @Override
    public void run() {
        if(this.get() == 0 && this.compareAndSet(0, 2)) {
            this.observer.onNext(this.value);
            if(this.get() == 2) {
                this.lazySet(3);
                this.observer.onComplete();
            }
        }
    }
}

