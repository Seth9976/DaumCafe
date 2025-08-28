package io.reactivex.internal.disposables;

import A7.f;
import com.google.common.base.z;
import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;

public final class CancellableDisposable extends AtomicReference implements b {
    private static final long serialVersionUID = 0x4F5C453163A88DC2L;

    public CancellableDisposable(f f0) {
        super(f0);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.get() != null) {
            z.y(this.getAndSet(null));
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == null;
    }
}

