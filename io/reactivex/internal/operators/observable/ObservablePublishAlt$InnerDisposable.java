package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservablePublishAlt.InnerDisposable extends AtomicReference implements b {
    final H downstream;
    private static final long serialVersionUID = 0x6792B17B164ED850L;

    public ObservablePublishAlt.InnerDisposable(H h0, ObservablePublishAlt.PublishConnection observablePublishAlt$PublishConnection0) {
        super();
        this.downstream = h0;
        this.lazySet(observablePublishAlt$PublishConnection0);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        ObservablePublishAlt.PublishConnection observablePublishAlt$PublishConnection0 = (ObservablePublishAlt.PublishConnection)this.getAndSet(null);
        if(observablePublishAlt$PublishConnection0 != null) {
            observablePublishAlt$PublishConnection0.remove(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == null;
    }
}

