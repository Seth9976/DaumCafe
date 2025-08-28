package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableReplay.ReplayObserver extends AtomicReference implements b, H {
    static final ObservableReplay.InnerDisposable[] EMPTY = null;
    static final ObservableReplay.InnerDisposable[] TERMINATED = null;
    final A2 buffer;
    boolean done;
    final AtomicReference observers;
    private static final long serialVersionUID = 0xF8979CCF2DCD053DL;
    final AtomicBoolean shouldConnect;

    static {
        ObservableReplay.ReplayObserver.EMPTY = new ObservableReplay.InnerDisposable[0];
        ObservableReplay.ReplayObserver.TERMINATED = new ObservableReplay.InnerDisposable[0];
    }

    public ObservableReplay.ReplayObserver(A2 a20) {
        super();
        this.buffer = a20;
        this.observers = new AtomicReference(ObservableReplay.ReplayObserver.EMPTY);
        this.shouldConnect = new AtomicBoolean();
    }

    public boolean add(ObservableReplay.InnerDisposable observableReplay$InnerDisposable0) {
        while(true) {
            ObservableReplay.InnerDisposable[] arr_observableReplay$InnerDisposable = (ObservableReplay.InnerDisposable[])this.observers.get();
            if(arr_observableReplay$InnerDisposable == ObservableReplay.ReplayObserver.TERMINATED) {
                return false;
            }
            ObservableReplay.InnerDisposable[] arr_observableReplay$InnerDisposable1 = new ObservableReplay.InnerDisposable[arr_observableReplay$InnerDisposable.length + 1];
            System.arraycopy(arr_observableReplay$InnerDisposable, 0, arr_observableReplay$InnerDisposable1, 0, arr_observableReplay$InnerDisposable.length);
            arr_observableReplay$InnerDisposable1[arr_observableReplay$InnerDisposable.length] = observableReplay$InnerDisposable0;
            AtomicReference atomicReference0 = this.observers;
            do {
                if(atomicReference0.compareAndSet(arr_observableReplay$InnerDisposable, arr_observableReplay$InnerDisposable1)) {
                    return true;
                }
            }
            while(atomicReference0.get() == arr_observableReplay$InnerDisposable);
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.observers.set(ObservableReplay.ReplayObserver.TERMINATED);
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.observers.get() == ObservableReplay.ReplayObserver.TERMINATED;
    }

    @Override  // v7.H
    public void onComplete() {
        if(!this.done) {
            this.done = true;
            this.buffer.complete();
            this.replayFinal();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(!this.done) {
            this.done = true;
            this.buffer.error(throwable0);
            this.replayFinal();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(!this.done) {
            this.buffer.next(object0);
            this.replay();
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.replay();
        }
    }

    public void remove(ObservableReplay.InnerDisposable observableReplay$InnerDisposable0) {
        ObservableReplay.InnerDisposable[] arr_observableReplay$InnerDisposable1;
        while(true) {
            ObservableReplay.InnerDisposable[] arr_observableReplay$InnerDisposable = (ObservableReplay.InnerDisposable[])this.observers.get();
            int v = arr_observableReplay$InnerDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_observableReplay$InnerDisposable[v1].equals(observableReplay$InnerDisposable0)) {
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
            if(v == 1) {
                arr_observableReplay$InnerDisposable1 = ObservableReplay.ReplayObserver.EMPTY;
            }
            else {
                ObservableReplay.InnerDisposable[] arr_observableReplay$InnerDisposable2 = new ObservableReplay.InnerDisposable[v - 1];
                System.arraycopy(arr_observableReplay$InnerDisposable, 0, arr_observableReplay$InnerDisposable2, 0, v1);
                System.arraycopy(arr_observableReplay$InnerDisposable, v1 + 1, arr_observableReplay$InnerDisposable2, v1, v - v1 - 1);
                arr_observableReplay$InnerDisposable1 = arr_observableReplay$InnerDisposable2;
            }
            AtomicReference atomicReference0 = this.observers;
            do {
                if(atomicReference0.compareAndSet(arr_observableReplay$InnerDisposable, arr_observableReplay$InnerDisposable1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_observableReplay$InnerDisposable);
        }
    }

    public void replay() {
        ObservableReplay.InnerDisposable[] arr_observableReplay$InnerDisposable = (ObservableReplay.InnerDisposable[])this.observers.get();
        for(int v = 0; v < arr_observableReplay$InnerDisposable.length; ++v) {
            this.buffer.replay(arr_observableReplay$InnerDisposable[v]);
        }
    }

    public void replayFinal() {
        ObservableReplay.InnerDisposable[] arr_observableReplay$InnerDisposable = (ObservableReplay.InnerDisposable[])this.observers.getAndSet(ObservableReplay.ReplayObserver.TERMINATED);
        for(int v = 0; v < arr_observableReplay$InnerDisposable.length; ++v) {
            this.buffer.replay(arr_observableReplay$InnerDisposable[v]);
        }
    }
}

