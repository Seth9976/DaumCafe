package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

public final class g2 implements F {
    public final AtomicReference b;

    public g2(AtomicReference atomicReference0) {
        super();
        this.b = atomicReference0;
    }

    @Override  // v7.F
    public void subscribe(H h0) {
        f2 f21;
        ObservablePublish.InnerDisposable observablePublish$InnerDisposable0 = new ObservablePublish.InnerDisposable(h0);
        h0.onSubscribe(observablePublish$InnerDisposable0);
        while(true) {
            AtomicReference atomicReference0 = this.b;
            f2 f20 = (f2)atomicReference0.get();
            if(f20 != null && !f20.isDisposed()) {
                f21 = f20;
                goto label_10;
            }
            f2 f22 = new f2(atomicReference0);
        alab1:
            do {
                if(atomicReference0.compareAndSet(f20, f22)) {
                    f21 = f22;
                }
                else {
                    continue;
                }
                while(true) {
                label_10:
                    AtomicReference atomicReference1 = f21.c;
                    ObservablePublish.InnerDisposable[] arr_observablePublish$InnerDisposable = (ObservablePublish.InnerDisposable[])atomicReference1.get();
                    if(arr_observablePublish$InnerDisposable == f2.g) {
                        break alab1;
                    }
                    ObservablePublish.InnerDisposable[] arr_observablePublish$InnerDisposable1 = new ObservablePublish.InnerDisposable[arr_observablePublish$InnerDisposable.length + 1];
                    System.arraycopy(arr_observablePublish$InnerDisposable, 0, arr_observablePublish$InnerDisposable1, 0, arr_observablePublish$InnerDisposable.length);
                    arr_observablePublish$InnerDisposable1[arr_observablePublish$InnerDisposable.length] = observablePublish$InnerDisposable0;
                label_16:
                    if(atomicReference1.compareAndSet(arr_observablePublish$InnerDisposable, arr_observablePublish$InnerDisposable1)) {
                        break;
                    }
                    if(atomicReference1.get() != arr_observablePublish$InnerDisposable) {
                        continue;
                    }
                    if(false) {
                        break;
                    }
                    goto label_16;
                }
                observablePublish$InnerDisposable0.setParent(f21);
                return;
            }
            while(atomicReference0.get() == f20);
        }
    }
}

