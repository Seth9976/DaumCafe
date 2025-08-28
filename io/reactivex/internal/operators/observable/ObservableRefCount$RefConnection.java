package io.reactivex.internal.operators.observable;

import A7.g;
import B7.c;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

final class ObservableRefCount.RefConnection extends AtomicReference implements g, Runnable {
    boolean connected;
    boolean disconnectedEarly;
    final t2 parent;
    private static final long serialVersionUID = 0xC0D3B02923EFE9DFL;
    long subscriberCount;
    b timer;

    public ObservableRefCount.RefConnection(t2 t20) {
        super();
        this.parent = t20;
    }

    public void accept(b b0) {
        DisposableHelper.replace(this, b0);
        t2 t20 = this.parent;
        __monitor_enter(t20);
        try {
            if(this.disconnectedEarly) {
                ((c)this.parent.b).resetIf(b0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(t20);
            throw throwable0;
        }
        __monitor_exit(t20);
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((b)object0));
    }

    @Override
    public void run() {
        this.parent.e(this);
    }
}

