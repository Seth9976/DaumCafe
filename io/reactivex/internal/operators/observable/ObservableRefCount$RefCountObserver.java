package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.H;

final class ObservableRefCount.RefCountObserver extends AtomicBoolean implements b, H {
    final ObservableRefCount.RefConnection connection;
    final H downstream;
    final t2 parent;
    private static final long serialVersionUID = 0x9908220FAAB56A59L;
    b upstream;

    public ObservableRefCount.RefCountObserver(H h0, t2 t20, ObservableRefCount.RefConnection observableRefCount$RefConnection0) {
        super();
        this.downstream = h0;
        this.parent = t20;
        this.connection = observableRefCount$RefConnection0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        SequentialDisposable sequentialDisposable0;
        this.upstream.dispose();
        if(this.compareAndSet(false, true)) {
            t2 t20 = this.parent;
            ObservableRefCount.RefConnection observableRefCount$RefConnection0 = this.connection;
            __monitor_enter(t20);
            if(t20.g != null && t20.g == observableRefCount$RefConnection0) {
                long v = observableRefCount$RefConnection0.subscriberCount - 1L;
                observableRefCount$RefConnection0.subscriberCount = v;
                if(v == 0L && observableRefCount$RefConnection0.connected) {
                    try {
                        if(t20.d == 0L) {
                            t20.e(observableRefCount$RefConnection0);
                            goto label_11;
                        }
                        goto label_13;
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(t20);
                        throw throwable0;
                    }
                label_11:
                    __monitor_exit(t20);
                    return;
                    try {
                    label_13:
                        sequentialDisposable0 = new SequentialDisposable();
                        observableRefCount$RefConnection0.timer = sequentialDisposable0;
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(t20);
                        throw throwable0;
                    }
                    __monitor_exit(t20);
                    sequentialDisposable0.replace(t20.f.scheduleDirect(observableRefCount$RefConnection0, t20.d, t20.e));
                    return;
                }
                __monitor_exit(t20);
                return;
            }
            __monitor_exit(t20);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.compareAndSet(false, true)) {
            this.parent.d(this.connection);
            this.downstream.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.compareAndSet(false, true)) {
            this.parent.d(this.connection);
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }
}

