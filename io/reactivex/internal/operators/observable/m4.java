package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Arrays;
import java.util.Iterator;
import v7.F;
import v7.H;

public final class m4 extends a {
    public final F[] c;
    public final Iterable d;
    public final o e;

    public m4(F f0, Iterable iterable0, o o0) {
        super(f0);
        this.c = null;
        this.d = iterable0;
        this.e = o0;
    }

    public m4(F f0, F[] arr_f, o o0) {
        super(f0);
        this.c = arr_f;
        this.d = null;
        this.e = o0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        int v;
        F[] arr_f = this.c;
        if(arr_f == null) {
            try {
                arr_f = new F[8];
                v = 0;
                Iterator iterator0 = this.d.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_17;
                    }
                    Object object0 = iterator0.next();
                    if(v == arr_f.length) {
                        arr_f = (F[])Arrays.copyOf(arr_f, (v >> 1) + v);
                    }
                    arr_f[v] = (F)object0;
                    ++v;
                }
            }
            catch(Throwable throwable0) {
            }
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, h0);
            return;
        }
        else {
            v = arr_f.length;
        }
    label_17:
        F f0 = this.b;
        if(v == 0) {
            new R1(f0, new l4(this)).subscribeActual(h0);
            return;
        }
        ObservableWithLatestFromMany.WithLatestFromObserver observableWithLatestFromMany$WithLatestFromObserver0 = new ObservableWithLatestFromMany.WithLatestFromObserver(h0, this.e, v);
        h0.onSubscribe(observableWithLatestFromMany$WithLatestFromObserver0);
        observableWithLatestFromMany$WithLatestFromObserver0.subscribe(arr_f, v);
        f0.subscribe(observableWithLatestFromMany$WithLatestFromObserver0);
    }
}

