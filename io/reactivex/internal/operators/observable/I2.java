package io.reactivex.internal.operators.observable;

import B7.c;
import C7.g;
import D7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.util.h;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

public final class i2 extends a implements c, g {
    public final F b;
    public final AtomicReference c;

    public i2(F f0) {
        super();
        this.b = f0;
        this.c = new AtomicReference();
    }

    @Override  // D7.a
    public void connect(A7.g g0) {
        ObservablePublishAlt.PublishConnection observablePublishAlt$PublishConnection0;
        while(true) {
            AtomicReference atomicReference0 = this.c;
            observablePublishAlt$PublishConnection0 = (ObservablePublishAlt.PublishConnection)atomicReference0.get();
            if(observablePublishAlt$PublishConnection0 != null && !observablePublishAlt$PublishConnection0.isDisposed()) {
                break;
            }
            ObservablePublishAlt.PublishConnection observablePublishAlt$PublishConnection1 = new ObservablePublishAlt.PublishConnection(atomicReference0);
        label_4:
            if(atomicReference0.compareAndSet(observablePublishAlt$PublishConnection0, observablePublishAlt$PublishConnection1)) {
                observablePublishAlt$PublishConnection0 = observablePublishAlt$PublishConnection1;
                break;
            }
            if(atomicReference0.get() != observablePublishAlt$PublishConnection0) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_4;
        }
        boolean z = !observablePublishAlt$PublishConnection0.connect.get() && observablePublishAlt$PublishConnection0.connect.compareAndSet(false, true);
        try {
            g0.accept(observablePublishAlt$PublishConnection0);
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            throw h.wrapOrThrow(throwable0);
        }
        if(z) {
            this.b.subscribe(observablePublishAlt$PublishConnection0);
        }
    }

    @Override  // B7.c
    public void resetIf(b b0) {
        AtomicReference atomicReference0 = this.c;
        while(!atomicReference0.compareAndSet(((ObservablePublishAlt.PublishConnection)b0), null) && atomicReference0.get() == ((ObservablePublishAlt.PublishConnection)b0)) {
        }
    }

    @Override  // C7.g
    public F source() {
        return this.b;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        ObservablePublishAlt.PublishConnection observablePublishAlt$PublishConnection0;
        while(true) {
            AtomicReference atomicReference0 = this.c;
            observablePublishAlt$PublishConnection0 = (ObservablePublishAlt.PublishConnection)atomicReference0.get();
            if(observablePublishAlt$PublishConnection0 != null) {
                break;
            }
            ObservablePublishAlt.PublishConnection observablePublishAlt$PublishConnection1 = new ObservablePublishAlt.PublishConnection(atomicReference0);
        label_4:
            if(atomicReference0.compareAndSet(null, observablePublishAlt$PublishConnection1)) {
                observablePublishAlt$PublishConnection0 = observablePublishAlt$PublishConnection1;
                break;
            }
            if(atomicReference0.get() != null) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_4;
        }
        ObservablePublishAlt.InnerDisposable observablePublishAlt$InnerDisposable0 = new ObservablePublishAlt.InnerDisposable(h0, observablePublishAlt$PublishConnection0);
        h0.onSubscribe(observablePublishAlt$InnerDisposable0);
        if(observablePublishAlt$PublishConnection0.add(observablePublishAlt$InnerDisposable0)) {
            if(observablePublishAlt$InnerDisposable0.isDisposed()) {
                observablePublishAlt$PublishConnection0.remove(observablePublishAlt$InnerDisposable0);
            }
            return;
        }
        Throwable throwable0 = observablePublishAlt$PublishConnection0.error;
        if(throwable0 != null) {
            h0.onError(throwable0);
            return;
        }
        h0.onComplete();
    }
}

