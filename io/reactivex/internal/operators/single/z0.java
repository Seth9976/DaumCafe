package io.reactivex.internal.operators.single;

import A7.o;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import v7.N;
import v7.Q;
import v7.U;

public final class z0 extends N {
    public final Iterable b;
    public final o c;

    public z0(Iterable iterable0, o o0) {
        super();
        this.b = iterable0;
        this.c = o0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        int v1;
        U[] arr_u;
        try {
            arr_u = new U[8];
            v1 = 0;
            Iterator iterator0 = this.b.iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    goto label_18;
                }
                Object object0 = iterator0.next();
                if(((U)object0) == null) {
                    EmptyDisposable.error(new NullPointerException("One of the sources is null"), q0);
                    return;
                }
                if(v1 == arr_u.length) {
                    arr_u = (U[])Arrays.copyOf(arr_u, (v1 >> 2) + v1);
                }
                arr_u[v1] = (U)object0;
                ++v1;
            }
        }
        catch(Throwable throwable0) {
        }
        c.throwIfFatal(throwable0);
        EmptyDisposable.error(throwable0, q0);
        return;
    label_18:
        if(v1 == 0) {
            EmptyDisposable.error(new NoSuchElementException(), q0);
            return;
        }
        if(v1 == 1) {
            arr_u[0].subscribe(new g0(q0, new y0(this)));
            return;
        }
        SingleZipArray.ZipCoordinator singleZipArray$ZipCoordinator0 = new SingleZipArray.ZipCoordinator(q0, v1, this.c);
        q0.onSubscribe(singleZipArray$ZipCoordinator0);
        for(int v = 0; v < v1 && !singleZipArray$ZipCoordinator0.isDisposed(); ++v) {
            arr_u[v].subscribe(singleZipArray$ZipCoordinator0.observers[v]);
        }
    }
}

