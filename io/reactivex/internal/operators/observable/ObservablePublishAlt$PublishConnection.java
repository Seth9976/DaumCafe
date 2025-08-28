package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservablePublishAlt.PublishConnection extends AtomicReference implements b, H {
    static final ObservablePublishAlt.InnerDisposable[] EMPTY = null;
    static final ObservablePublishAlt.InnerDisposable[] TERMINATED = null;
    final AtomicBoolean connect;
    final AtomicReference current;
    Throwable error;
    private static final long serialVersionUID = 0xD2E099696D82FD2CL;
    final AtomicReference upstream;

    static {
        ObservablePublishAlt.PublishConnection.EMPTY = new ObservablePublishAlt.InnerDisposable[0];
        ObservablePublishAlt.PublishConnection.TERMINATED = new ObservablePublishAlt.InnerDisposable[0];
    }

    public ObservablePublishAlt.PublishConnection(AtomicReference atomicReference0) {
        super();
        this.connect = new AtomicBoolean();
        this.current = atomicReference0;
        this.upstream = new AtomicReference();
        this.lazySet(ObservablePublishAlt.PublishConnection.EMPTY);
    }

    public boolean add(ObservablePublishAlt.InnerDisposable observablePublishAlt$InnerDisposable0) {
        do {
            ObservablePublishAlt.InnerDisposable[] arr_observablePublishAlt$InnerDisposable = (ObservablePublishAlt.InnerDisposable[])this.get();
            if(arr_observablePublishAlt$InnerDisposable == ObservablePublishAlt.PublishConnection.TERMINATED) {
                return false;
            }
            ObservablePublishAlt.InnerDisposable[] arr_observablePublishAlt$InnerDisposable1 = new ObservablePublishAlt.InnerDisposable[arr_observablePublishAlt$InnerDisposable.length + 1];
            System.arraycopy(arr_observablePublishAlt$InnerDisposable, 0, arr_observablePublishAlt$InnerDisposable1, 0, arr_observablePublishAlt$InnerDisposable.length);
            arr_observablePublishAlt$InnerDisposable1[arr_observablePublishAlt$InnerDisposable.length] = observablePublishAlt$InnerDisposable0;
        }
        while(!this.compareAndSet(arr_observablePublishAlt$InnerDisposable, arr_observablePublishAlt$InnerDisposable1));
        return true;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.getAndSet(ObservablePublishAlt.PublishConnection.TERMINATED);
        AtomicReference atomicReference0 = this.current;
        while(!atomicReference0.compareAndSet(this, null) && atomicReference0.get() == this) {
        }
        DisposableHelper.dispose(this.upstream);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == ObservablePublishAlt.PublishConnection.TERMINATED;
    }

    @Override  // v7.H
    public void onComplete() {
        this.upstream.lazySet(DisposableHelper.DISPOSED);
        ObservablePublishAlt.InnerDisposable[] arr_observablePublishAlt$InnerDisposable = (ObservablePublishAlt.InnerDisposable[])this.getAndSet(ObservablePublishAlt.PublishConnection.TERMINATED);
        for(int v = 0; v < arr_observablePublishAlt$InnerDisposable.length; ++v) {
            arr_observablePublishAlt$InnerDisposable[v].downstream.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        this.upstream.lazySet(DisposableHelper.DISPOSED);
        ObservablePublishAlt.InnerDisposable[] arr_observablePublishAlt$InnerDisposable = (ObservablePublishAlt.InnerDisposable[])this.getAndSet(ObservablePublishAlt.PublishConnection.TERMINATED);
        for(int v = 0; v < arr_observablePublishAlt$InnerDisposable.length; ++v) {
            arr_observablePublishAlt$InnerDisposable[v].downstream.onError(throwable0);
        }
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        ObservablePublishAlt.InnerDisposable[] arr_observablePublishAlt$InnerDisposable = (ObservablePublishAlt.InnerDisposable[])this.get();
        for(int v = 0; v < arr_observablePublishAlt$InnerDisposable.length; ++v) {
            arr_observablePublishAlt$InnerDisposable[v].downstream.onNext(object0);
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.upstream, b0);
    }

    public void remove(ObservablePublishAlt.InnerDisposable observablePublishAlt$InnerDisposable0) {
        do {
            ObservablePublishAlt.InnerDisposable[] arr_observablePublishAlt$InnerDisposable = (ObservablePublishAlt.InnerDisposable[])this.get();
            int v = arr_observablePublishAlt$InnerDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_observablePublishAlt$InnerDisposable[v1] == observablePublishAlt$InnerDisposable0) {
                        break;
                    }
                    else {
                        ++v1;
                        continue;
                    }
                }
                v1 = -1;
                break;
            }
            if(v1 < 0) {
                return;
            }
            ObservablePublishAlt.InnerDisposable[] arr_observablePublishAlt$InnerDisposable1 = ObservablePublishAlt.PublishConnection.EMPTY;
            if(v != 1) {
                arr_observablePublishAlt$InnerDisposable1 = new ObservablePublishAlt.InnerDisposable[v - 1];
                System.arraycopy(arr_observablePublishAlt$InnerDisposable, 0, arr_observablePublishAlt$InnerDisposable1, 0, v1);
                System.arraycopy(arr_observablePublishAlt$InnerDisposable, v1 + 1, arr_observablePublishAlt$InnerDisposable1, v1, v - v1 - 1);
            }
        }
        while(!this.compareAndSet(arr_observablePublishAlt$InnerDisposable, arr_observablePublishAlt$InnerDisposable1));
    }
}

