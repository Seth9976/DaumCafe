package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import java.util.Iterator;
import v7.A;
import v7.H;

public final class b1 extends A {
    public final Iterable b;

    public b1(Iterable iterable0) {
        super();
        this.b = iterable0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        Object object1;
        Iterator iterator0;
        try {
            iterator0 = this.b.iterator();
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, h0);
            return;
        }
        try {
            if(!iterator0.hasNext()) {
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            EmptyDisposable.error(throwable1, h0);
            return;
        }
    label_12:
        EmptyDisposable.complete(h0);
        return;
    label_14:
        a1 a10 = new a1(h0, iterator0);
        h0.onSubscribe(a10);
        if(!a10.e) {
            Iterator iterator1 = a10.c;
            H h1 = a10.b;
            while(!a10.isDisposed()) {
                try {
                    Object object0 = iterator1.next();
                    object1 = N.requireNonNull(object0, "The iterator returned a null value");
                }
                catch(Throwable throwable2) {
                    c.throwIfFatal(throwable2);
                    h1.onError(throwable2);
                    return;
                }
                h1.onNext(object1);
                if(a10.isDisposed()) {
                    break;
                }
                try {
                    if(!iterator1.hasNext()) {
                        goto label_35;
                    }
                    goto label_38;
                }
                catch(Throwable throwable3) {
                    c.throwIfFatal(throwable3);
                    h1.onError(throwable3);
                    return;
                }
            label_35:
                if(a10.isDisposed()) {
                    break;
                }
                h1.onComplete();
                return;
            label_38:
                if(false) {
                    break;
                }
            }
        }
    }
}

