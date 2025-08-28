package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.b;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

public final class n4 implements H {
    public final ObservableZip.ZipCoordinator b;
    public final b c;
    public volatile boolean d;
    public Throwable e;
    public final AtomicReference f;

    public n4(ObservableZip.ZipCoordinator observableZip$ZipCoordinator0, int v) {
        super();
        this.f = new AtomicReference();
        this.b = observableZip$ZipCoordinator0;
        this.c = new b(v);
    }

    public void dispose() {
        DisposableHelper.dispose(this.f);
    }

    @Override  // v7.H
    public void onComplete() {
        this.d = true;
        this.b.drain();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.e = throwable0;
        this.d = true;
        this.b.drain();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.c.offer(object0);
        this.b.drain();
    }

    @Override  // v7.H
    public void onSubscribe(io.reactivex.disposables.b b0) {
        DisposableHelper.setOnce(this.f, b0);
    }
}

