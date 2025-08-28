package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.Arrays;
import java.util.Iterator;
import oe.b;
import oe.c;
import v7.j;

public final class n4 extends a {
    public final b[] d;
    public final Iterable e;
    public final o f;

    public n4(j j0, Iterable iterable0, o o0) {
        super(j0);
        this.d = null;
        this.e = iterable0;
        this.f = o0;
    }

    public n4(j j0, b[] arr_b, o o0) {
        super(j0);
        this.d = arr_b;
        this.e = null;
        this.f = o0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        int v;
        b[] arr_b = this.d;
        if(arr_b == null) {
            try {
                arr_b = new b[8];
                v = 0;
                Iterator iterator0 = this.e.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_17;
                    }
                    Object object0 = iterator0.next();
                    if(v == arr_b.length) {
                        arr_b = (b[])Arrays.copyOf(arr_b, (v >> 1) + v);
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
    label_17:
        j j0 = this.c;
        if(v == 0) {
            new T1(j0, new m4(this)).subscribeActual(c0);
            return;
        }
        FlowableWithLatestFromMany.WithLatestFromSubscriber flowableWithLatestFromMany$WithLatestFromSubscriber0 = new FlowableWithLatestFromMany.WithLatestFromSubscriber(c0, this.f, v);
        c0.onSubscribe(flowableWithLatestFromMany$WithLatestFromSubscriber0);
        flowableWithLatestFromMany$WithLatestFromSubscriber0.subscribe(arr_b, v);
        j0.subscribe(flowableWithLatestFromMany$WithLatestFromSubscriber0);
    }
}

