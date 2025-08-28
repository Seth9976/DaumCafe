package io.reactivex.internal.operators.single;

import io.reactivex.disposables.a;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.N;
import v7.Q;
import v7.U;

public final class b extends N {
    public final U[] b;
    public final Iterable c;

    public b(U[] arr_u, Iterable iterable0) {
        super();
        this.b = arr_u;
        this.c = iterable0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        int v;
        U[] arr_u = this.b;
        if(arr_u == null) {
            try {
                arr_u = new U[8];
                v = 0;
                Iterator iterator0 = this.c.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_22;
                    }
                    Object object0 = iterator0.next();
                    if(((U)object0) == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), q0);
                        return;
                    }
                    if(v == arr_u.length) {
                        U[] arr_u1 = new U[(v >> 2) + v];
                        System.arraycopy(arr_u, 0, arr_u1, 0, v);
                        arr_u = arr_u1;
                    }
                    arr_u[v] = (U)object0;
                    ++v;
                }
            }
            catch(Throwable throwable0) {
            }
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, q0);
            return;
        }
        else {
            v = arr_u.length;
        }
    label_22:
        AtomicBoolean atomicBoolean0 = new AtomicBoolean();
        a a0 = new a();
        q0.onSubscribe(a0);
        for(int v1 = 0; v1 < v; ++v1) {
            U u0 = arr_u[v1];
            if(a0.isDisposed()) {
                return;
            }
            if(u0 == null) {
                a0.dispose();
                NullPointerException nullPointerException0 = new NullPointerException("One of the sources is null");
                if(atomicBoolean0.compareAndSet(false, true)) {
                    q0.onError(nullPointerException0);
                    return;
                }
                F7.a.onError(nullPointerException0);
                return;
            }
            u0.subscribe(new io.reactivex.internal.operators.single.a(q0, a0, atomicBoolean0));
        }
    }
}

