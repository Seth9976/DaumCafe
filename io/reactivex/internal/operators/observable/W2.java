package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import io.reactivex.subjects.f;
import io.reactivex.subjects.k;
import v7.F;
import v7.H;

public final class w2 extends a {
    public final o c;

    public w2(F f0, o o0) {
        super(f0);
        this.c = o0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        F f0;
        k k0 = f.create().toSerialized();
        try {
            f0 = (F)N.requireNonNull(this.c.apply(k0), "The handler returned a null ObservableSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, h0);
            return;
        }
        ObservableRepeatWhen.RepeatWhenObserver observableRepeatWhen$RepeatWhenObserver0 = new ObservableRepeatWhen.RepeatWhenObserver(h0, k0, this.b);
        h0.onSubscribe(observableRepeatWhen$RepeatWhenObserver0);
        f0.subscribe(observableRepeatWhen$RepeatWhenObserver0.inner);
        observableRepeatWhen$RepeatWhenObserver0.subscribeNext();
    }
}

