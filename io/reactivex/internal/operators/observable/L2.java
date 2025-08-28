package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import io.reactivex.subjects.f;
import v7.F;
import v7.H;

public final class l2 extends a {
    public final o c;

    public l2(F f0, o o0) {
        super(f0);
        this.c = o0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        F f1;
        f f0 = f.create();
        try {
            f1 = (F)N.requireNonNull(this.c.apply(f0), "The selector returned a null ObservableSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, h0);
            return;
        }
        ObservablePublishSelector.TargetObserver observablePublishSelector$TargetObserver0 = new ObservablePublishSelector.TargetObserver(h0);
        f1.subscribe(observablePublishSelector$TargetObserver0);
        k2 k20 = new k2(f0, observablePublishSelector$TargetObserver0);
        this.b.subscribe(k20);
    }
}

