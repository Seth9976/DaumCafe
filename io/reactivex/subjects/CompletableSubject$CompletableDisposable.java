package io.reactivex.subjects;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;

final class CompletableSubject.CompletableDisposable extends AtomicReference implements b {
    final d downstream;
    private static final long serialVersionUID = -7650903191002190468L;

    public CompletableSubject.CompletableDisposable(d d0, io.reactivex.subjects.d d1) {
        super();
        this.downstream = d0;
        this.lazySet(d1);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        io.reactivex.subjects.d d0 = (io.reactivex.subjects.d)this.getAndSet(null);
        if(d0 != null) {
            d0.d(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == null;
    }
}

