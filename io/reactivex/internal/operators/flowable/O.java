package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.Iterator;
import oe.b;
import oe.c;
import v7.j;

public final class o extends j {
    public final b[] c;
    public final Iterable d;

    public o(b[] arr_b, Iterable iterable0) {
        super();
        this.c = arr_b;
        this.d = iterable0;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        int v;
        b[] arr_b = this.c;
        if(arr_b == null) {
            try {
                arr_b = new b[8];
                v = 0;
                Iterator iterator0 = this.d.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_22;
                    }
                    Object object0 = iterator0.next();
                    if(((b)object0) == null) {
                        EmptySubscription.error(new NullPointerException("One of the sources is null"), c0);
                        return;
                    }
                    if(v == arr_b.length) {
                        b[] arr_b1 = new b[(v >> 2) + v];
                        System.arraycopy(arr_b, 0, arr_b1, 0, v);
                        arr_b = arr_b1;
                    }
                    arr_b[v] = (b)object0;
                    ++v;
                }
            }
            catch(Throwable throwable0) {
            }
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, c0);
            return;
        }
        else {
            v = arr_b.length;
        }
    label_22:
        if(v == 0) {
            EmptySubscription.complete(c0);
            return;
        }
        if(v == 1) {
            arr_b[0].subscribe(c0);
            return;
        }
        new n(c0, v).subscribe(arr_b);
    }
}

