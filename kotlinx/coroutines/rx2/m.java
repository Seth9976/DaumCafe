package kotlinx.coroutines.rx2;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.channels.BufferedChannel;
import v7.H;
import v7.t;

public final class m extends BufferedChannel implements H, t {
    private volatile Object _subscription$volatile;
    public static final AtomicReferenceFieldUpdater m;

    static {
        m.m = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_subscription$volatile");
    }

    public m() {
        super(0x7FFFFFFF, null, 2, null);
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public void onClosedIdempotent() {
        b b0 = (b)m.m.getAndSet(this, null);
        if(b0 != null) {
            b0.dispose();
        }
    }

    @Override  // v7.H, v7.t
    public void onComplete() {
        this.close(null);
    }

    @Override  // v7.H, v7.t
    public void onError(Throwable throwable0) {
        this.close(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.trySend-JP2dKIU(object0);
    }

    @Override  // v7.H, v7.t
    public void onSubscribe(b b0) {
        m.m.set(this, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.trySend-JP2dKIU(object0);
        this.close(null);
    }
}

