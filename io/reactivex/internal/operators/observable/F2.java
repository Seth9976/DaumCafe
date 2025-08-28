package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

public final class f2 implements b, H {
    public final AtomicReference b;
    public final AtomicReference c;
    public final AtomicBoolean d;
    public final AtomicReference e;
    public static final ObservablePublish.InnerDisposable[] f;
    public static final ObservablePublish.InnerDisposable[] g;

    static {
        f2.f = new ObservablePublish.InnerDisposable[0];
        f2.g = new ObservablePublish.InnerDisposable[0];
    }

    public f2(AtomicReference atomicReference0) {
        super();
        this.e = new AtomicReference();
        this.c = new AtomicReference(f2.f);
        this.b = atomicReference0;
        this.d = new AtomicBoolean();
    }

    public final void a(ObservablePublish.InnerDisposable observablePublish$InnerDisposable0) {
        ObservablePublish.InnerDisposable[] arr_observablePublish$InnerDisposable1;
        while(true) {
            AtomicReference atomicReference0 = this.c;
            ObservablePublish.InnerDisposable[] arr_observablePublish$InnerDisposable = (ObservablePublish.InnerDisposable[])atomicReference0.get();
            int v = arr_observablePublish$InnerDisposable.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_observablePublish$InnerDisposable[v1].equals(observablePublish$InnerDisposable0)) {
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
                arr_observablePublish$InnerDisposable1 = f2.f;
            }
            else {
                ObservablePublish.InnerDisposable[] arr_observablePublish$InnerDisposable2 = new ObservablePublish.InnerDisposable[v - 1];
                System.arraycopy(arr_observablePublish$InnerDisposable, 0, arr_observablePublish$InnerDisposable2, 0, v1);
                System.arraycopy(arr_observablePublish$InnerDisposable, v1 + 1, arr_observablePublish$InnerDisposable2, v1, v - v1 - 1);
                arr_observablePublish$InnerDisposable1 = arr_observablePublish$InnerDisposable2;
            }
            do {
                if(atomicReference0.compareAndSet(arr_observablePublish$InnerDisposable, arr_observablePublish$InnerDisposable1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_observablePublish$InnerDisposable);
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(((ObservablePublish.InnerDisposable[])this.c.getAndSet(f2.g)) != f2.g) {
            while(!this.b.compareAndSet(this, null) && this.b.get() == this) {
            }
            DisposableHelper.dispose(this.e);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c.get() == f2.g;
    }

    @Override  // v7.H
    public void onComplete() {
        while(!this.b.compareAndSet(this, null) && this.b.get() == this) {
        }
        ObservablePublish.InnerDisposable[] arr_observablePublish$InnerDisposable = (ObservablePublish.InnerDisposable[])this.c.getAndSet(f2.g);
        for(int v = 0; v < arr_observablePublish$InnerDisposable.length; ++v) {
            arr_observablePublish$InnerDisposable[v].child.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        while(!this.b.compareAndSet(this, null) && this.b.get() == this) {
        }
        ObservablePublish.InnerDisposable[] arr_observablePublish$InnerDisposable = (ObservablePublish.InnerDisposable[])this.c.getAndSet(f2.g);
        if(arr_observablePublish$InnerDisposable.length != 0) {
            for(int v = 0; v < arr_observablePublish$InnerDisposable.length; ++v) {
                arr_observablePublish$InnerDisposable[v].child.onError(throwable0);
            }
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        ObservablePublish.InnerDisposable[] arr_observablePublish$InnerDisposable = (ObservablePublish.InnerDisposable[])this.c.get();
        for(int v = 0; v < arr_observablePublish$InnerDisposable.length; ++v) {
            arr_observablePublish$InnerDisposable[v].child.onNext(object0);
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.e, b0);
    }
}

