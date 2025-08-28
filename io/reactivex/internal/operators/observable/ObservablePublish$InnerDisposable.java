package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservablePublish.InnerDisposable extends AtomicReference implements b {
    final H child;
    private static final long serialVersionUID = 0xF0BB0DB025B8EBE8L;

    public ObservablePublish.InnerDisposable(H h0) {
        super();
        this.child = h0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        Object object0 = this.getAndSet(this);
        if(object0 != null && object0 != this) {
            ((f2)object0).a(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == this;
    }

    public void setParent(f2 f20) {
        if(!this.compareAndSet(null, f20)) {
            f20.a(this);
        }
    }
}

