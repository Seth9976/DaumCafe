package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.a;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.q;
import v7.t;
import v7.w;

public final class c extends q {
    public final w[] b;
    public final Iterable c;

    public c(w[] arr_w, Iterable iterable0) {
        super();
        this.b = arr_w;
        this.c = iterable0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        int v;
        w[] arr_w = this.b;
        if(arr_w == null) {
            try {
                arr_w = new w[8];
                v = 0;
                Iterator iterator0 = this.c.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_22;
                    }
                    Object object0 = iterator0.next();
                    if(((w)object0) == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), t0);
                        return;
                    }
                    if(v == arr_w.length) {
                        w[] arr_w1 = new w[(v >> 2) + v];
                        System.arraycopy(arr_w, 0, arr_w1, 0, v);
                        arr_w = arr_w1;
                    }
                    arr_w[v] = (w)object0;
                    ++v;
                }
            }
            catch(Throwable throwable0) {
            }
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, t0);
            return;
        }
        else {
            v = arr_w.length;
        }
    label_22:
        a a0 = new a();
        t0.onSubscribe(a0);
        AtomicBoolean atomicBoolean0 = new AtomicBoolean();
        for(int v1 = 0; v1 < v; ++v1) {
            w w0 = arr_w[v1];
            if(a0.isDisposed()) {
                return;
            }
            if(w0 == null) {
                a0.dispose();
                NullPointerException nullPointerException0 = new NullPointerException("One of the MaybeSources is null");
                if(atomicBoolean0.compareAndSet(false, true)) {
                    t0.onError(nullPointerException0);
                    return;
                }
                F7.a.onError(nullPointerException0);
                return;
            }
            ((q)w0).subscribe(new b(t0, a0, atomicBoolean0));
        }
        if(v == 0) {
            t0.onComplete();
        }
    }
}

