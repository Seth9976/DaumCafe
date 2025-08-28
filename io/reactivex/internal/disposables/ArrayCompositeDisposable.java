package io.reactivex.internal.disposables;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ArrayCompositeDisposable extends AtomicReferenceArray implements b {
    private static final long serialVersionUID = 0x261D229F8C0B4B20L;

    public ArrayCompositeDisposable(int v) {
        super(v);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.get(0) != DisposableHelper.DISPOSED) {
            int v1 = this.length();
            for(int v = 0; v < v1; ++v) {
                b b0 = (b)this.get(v);
                DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
                if(b0 != disposableHelper0) {
                    b b1 = (b)this.getAndSet(v, disposableHelper0);
                    if(b1 != disposableHelper0 && b1 != null) {
                        b1.dispose();
                    }
                }
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get(0) == DisposableHelper.DISPOSED;
    }

    public b replaceResource(int v, b b0) {
        b b1;
        do {
            b1 = (b)this.get(v);
            if(b1 == DisposableHelper.DISPOSED) {
                b0.dispose();
                return null;
            }
        }
        while(!this.compareAndSet(v, b1, b0));
        return b1;
    }

    public boolean setResource(int v, b b0) {
        b b1;
        do {
            b1 = (b)this.get(v);
            if(b1 == DisposableHelper.DISPOSED) {
                b0.dispose();
                return false;
            }
        }
        while(!this.compareAndSet(v, b1, b0));
        if(b1 != null) {
            b1.dispose();
        }
        return true;
    }
}

