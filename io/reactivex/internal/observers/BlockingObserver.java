package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

public final class BlockingObserver extends AtomicReference implements b, H {
    public static final Object TERMINATED = null;
    final Queue queue;
    private static final long serialVersionUID = 0xBC551743F607B3E4L;

    static {
        BlockingObserver.TERMINATED = new Object();
    }

    public BlockingObserver(Queue queue0) {
        super();
        this.queue = queue0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(DisposableHelper.dispose(this)) {
            this.queue.offer(BlockingObserver.TERMINATED);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == DisposableHelper.DISPOSED;
    }

    @Override  // v7.H
    public void onComplete() {
        Object object0 = NotificationLite.complete();
        this.queue.offer(object0);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        Object object0 = NotificationLite.error(throwable0);
        this.queue.offer(object0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.queue.offer(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

