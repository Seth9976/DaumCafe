package kotlinx.coroutines.rx2;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.channels.B;
import kotlinx.coroutines.channels.t;
import kotlinx.coroutines.channels.y;
import v7.H;

public final class h implements H {
    public final y b;
    public final AtomicReference c;

    public h(AtomicReference atomicReference0, y y0) {
        super();
        this.b = y0;
        this.c = atomicReference0;
    }

    @Override  // v7.H
    public void onComplete() {
        B.close$default(this.b, null, 1, null);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.b.close(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        try {
            t.trySendBlocking(this.b, object0);
        }
        catch(InterruptedException unused_ex) {
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        while(true) {
            AtomicReference atomicReference0 = this.c;
            if(atomicReference0.compareAndSet(null, b0)) {
                break;
            }
            if(atomicReference0.get() != null) {
                b0.dispose();
                return;
            }
        }
    }
}

