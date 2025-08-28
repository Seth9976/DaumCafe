package io.reactivex.subjects;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;

final class SingleSubject.SingleDisposable extends AtomicReference implements b {
    final Q downstream;
    private static final long serialVersionUID = -7650903191002190468L;

    public SingleSubject.SingleDisposable(Q q0, j j0) {
        super();
        this.downstream = q0;
        this.lazySet(j0);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        j j0 = (j)this.getAndSet(null);
        if(j0 != null) {
            j0.c(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == null;
    }
}

