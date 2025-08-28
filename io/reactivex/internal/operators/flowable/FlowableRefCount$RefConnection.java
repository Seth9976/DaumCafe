package io.reactivex.internal.operators.flowable;

import A7.g;
import B7.c;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

final class FlowableRefCount.RefConnection extends AtomicReference implements g, Runnable {
    boolean connected;
    boolean disconnectedEarly;
    final z2 parent;
    private static final long serialVersionUID = 0xC0D3B02923EFE9DFL;
    long subscriberCount;
    b timer;

    public FlowableRefCount.RefConnection(z2 z20) {
        super();
        this.parent = z20;
    }

    public void accept(b b0) {
        DisposableHelper.replace(this, b0);
        z2 z20 = this.parent;
        __monitor_enter(z20);
        try {
            if(this.disconnectedEarly) {
                ((c)this.parent.c).resetIf(b0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(z20);
            throw throwable0;
        }
        __monitor_exit(z20);
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((b)object0));
    }

    @Override
    public void run() {
        this.parent.f(this);
    }
}

