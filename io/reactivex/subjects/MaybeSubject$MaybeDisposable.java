package io.reactivex.subjects;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

final class MaybeSubject.MaybeDisposable extends AtomicReference implements b {
    final t downstream;
    private static final long serialVersionUID = -7650903191002190468L;

    public MaybeSubject.MaybeDisposable(t t0, e e0) {
        super();
        this.downstream = t0;
        this.lazySet(e0);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        e e0 = (e)this.getAndSet(null);
        if(e0 != null) {
            e0.a(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == null;
    }
}

