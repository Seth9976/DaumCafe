package io.reactivex.internal.operators.maybe;

import A7.o;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Arrays;
import java.util.Iterator;
import v7.q;
import v7.t;
import v7.w;

public final class e1 extends q {
    public final Iterable b;
    public final o c;

    public e1(Iterable iterable0, o o0) {
        super();
        this.b = iterable0;
        this.c = o0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        int v1;
        w[] arr_w;
        try {
            arr_w = new w[8];
            v1 = 0;
            Iterator iterator0 = this.b.iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    goto label_18;
                }
                Object object0 = iterator0.next();
                if(((w)object0) == null) {
                    EmptyDisposable.error(new NullPointerException("One of the sources is null"), t0);
                    return;
                }
                if(v1 == arr_w.length) {
                    arr_w = (w[])Arrays.copyOf(arr_w, (v1 >> 2) + v1);
                }
                arr_w[v1] = (w)object0;
                ++v1;
            }
        }
        catch(Throwable throwable0) {
        }
        c.throwIfFatal(throwable0);
        EmptyDisposable.error(throwable0, t0);
        return;
    label_18:
        if(v1 == 0) {
            EmptyDisposable.complete(t0);
            return;
        }
        if(v1 == 1) {
            ((q)arr_w[0]).subscribe(new u0(t0, new d1(this)));
            return;
        }
        MaybeZipArray.ZipCoordinator maybeZipArray$ZipCoordinator0 = new MaybeZipArray.ZipCoordinator(t0, v1, this.c);
        t0.onSubscribe(maybeZipArray$ZipCoordinator0);
        for(int v = 0; v < v1 && !maybeZipArray$ZipCoordinator0.isDisposed(); ++v) {
            ((q)arr_w[v]).subscribe(maybeZipArray$ZipCoordinator0.observers[v]);
        }
    }
}

