package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.a;
import v7.d;
import v7.g;

public final class b extends a {
    public final g[] b;
    public final Iterable c;

    public b(g[] arr_g, Iterable iterable0) {
        super();
        this.b = arr_g;
        this.c = iterable0;
    }

    @Override  // v7.a
    public void subscribeActual(d d0) {
        int v;
        g[] arr_g = this.b;
        if(arr_g == null) {
            try {
                arr_g = new g[8];
                v = 0;
                Iterator iterator0 = this.c.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_22;
                    }
                    Object object0 = iterator0.next();
                    if(((g)object0) == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), d0);
                        return;
                    }
                    if(v == arr_g.length) {
                        g[] arr_g1 = new g[(v >> 2) + v];
                        System.arraycopy(arr_g, 0, arr_g1, 0, v);
                        arr_g = arr_g1;
                    }
                    arr_g[v] = (g)object0;
                    ++v;
                }
            }
            catch(Throwable throwable0) {
            }
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, d0);
            return;
        }
        else {
            v = arr_g.length;
        }
    label_22:
        io.reactivex.disposables.a a0 = new io.reactivex.disposables.a();
        d0.onSubscribe(a0);
        AtomicBoolean atomicBoolean0 = new AtomicBoolean();
        for(int v1 = 0; v1 < v; ++v1) {
            g g0 = arr_g[v1];
            if(a0.isDisposed()) {
                return;
            }
            if(g0 == null) {
                NullPointerException nullPointerException0 = new NullPointerException("One of the sources is null");
                if(atomicBoolean0.compareAndSet(false, true)) {
                    a0.dispose();
                    d0.onError(nullPointerException0);
                    return;
                }
                F7.a.onError(nullPointerException0);
                return;
            }
            g0.subscribe(new io.reactivex.internal.operators.completable.a(a0, atomicBoolean0, d0));
        }
        if(v == 0) {
            d0.onComplete();
        }
    }
}

