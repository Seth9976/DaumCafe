package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import v7.A;
import v7.F;
import v7.H;

public final class p extends A {
    public final F[] b;
    public final Iterable c;

    public p(F[] arr_f, Iterable iterable0) {
        super();
        this.b = arr_f;
        this.c = iterable0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        int v;
        F[] arr_f = this.b;
        if(arr_f == null) {
            try {
                arr_f = new F[8];
                v = 0;
                Iterator iterator0 = this.c.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_22;
                    }
                    Object object0 = iterator0.next();
                    if(((F)object0) == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), h0);
                        return;
                    }
                    if(v == arr_f.length) {
                        F[] arr_f1 = new F[(v >> 2) + v];
                        System.arraycopy(arr_f, 0, arr_f1, 0, v);
                        arr_f = arr_f1;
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
    label_22:
        if(v == 0) {
            EmptyDisposable.complete(h0);
            return;
        }
        if(v == 1) {
            arr_f[0].subscribe(h0);
            return;
        }
        new o(h0, v).subscribe(arr_f);
    }
}

