package io.reactivex.internal.operators.maybe;

import A7.d;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.M;
import java.util.concurrent.atomic.AtomicInteger;
import v7.Q;
import v7.q;
import v7.w;

final class MaybeEqualSingle.EqualCoordinator extends AtomicInteger implements b {
    final Q downstream;
    final d isEqual;
    final MaybeEqualSingle.EqualObserver observer1;
    final MaybeEqualSingle.EqualObserver observer2;

    public MaybeEqualSingle.EqualCoordinator(Q q0, d d0) {
        super(2);
        this.downstream = q0;
        this.isEqual = d0;
        this.observer1 = new MaybeEqualSingle.EqualObserver(this);
        this.observer2 = new MaybeEqualSingle.EqualObserver(this);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.observer1.dispose();
        this.observer2.dispose();
    }

    public void done() {
        boolean z;
        if(this.decrementAndGet() == 0) {
            Object object0 = this.observer1.value;
            Object object1 = this.observer2.value;
            if(object0 != null && object1 != null) {
                try {
                    z = ((M)this.isEqual).test(object0, object1);
                }
                catch(Throwable throwable0) {
                    c.throwIfFatal(throwable0);
                    this.downstream.onError(throwable0);
                    return;
                }
                this.downstream.onSuccess(Boolean.valueOf(z));
                return;
            }
            this.downstream.onSuccess(Boolean.valueOf(object0 == null && object1 == null));
        }
    }

    public void error(MaybeEqualSingle.EqualObserver maybeEqualSingle$EqualObserver0, Throwable throwable0) {
        if(this.getAndSet(0) > 0) {
            MaybeEqualSingle.EqualObserver maybeEqualSingle$EqualObserver1 = this.observer1;
            if(maybeEqualSingle$EqualObserver0 == maybeEqualSingle$EqualObserver1) {
                this.observer2.dispose();
            }
            else {
                maybeEqualSingle$EqualObserver1.dispose();
            }
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.observer1.get()));
    }

    public void subscribe(w w0, w w1) {
        ((q)w0).subscribe(this.observer1);
        ((q)w1).subscribe(this.observer2);
    }
}

