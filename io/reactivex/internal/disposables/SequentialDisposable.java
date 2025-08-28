package io.reactivex.internal.disposables;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;

public final class SequentialDisposable extends AtomicReference implements b {
    private static final long serialVersionUID = 0xF5860F8A57BA5918L;

    public SequentialDisposable() {
        super();
    }

    public SequentialDisposable(b b0) {
        super();
        this.lazySet(b0);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    public boolean replace(b b0) {
        return DisposableHelper.replace(this, b0);
    }

    public boolean update(b b0) {
        return DisposableHelper.set(this, b0);
    }
}

