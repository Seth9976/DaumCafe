package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.internal.subscriptions.EmptySubscription;
import oe.b;
import oe.c;
import v7.j;

public final class o4 extends j {
    public final b[] c;
    public final Iterable d;
    public final o e;
    public final int f;
    public final boolean g;

    public o4(b[] arr_b, Iterable iterable0, o o0, int v, boolean z) {
        super();
        this.c = arr_b;
        this.d = iterable0;
        this.e = o0;
        this.f = v;
        this.g = z;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        int v;
        b[] arr_b = this.c;
        if(arr_b == null) {
            arr_b = new b[8];
            v = 0;
            for(Object object0: this.d) {
                if(v == arr_b.length) {
                    b[] arr_b1 = new b[(v >> 2) + v];
                    System.arraycopy(arr_b, 0, arr_b1, 0, v);
                    arr_b = arr_b1;
                }
                arr_b[v] = (b)object0;
                ++v;
            }
        }
        else {
            v = arr_b.length;
        }
        if(v == 0) {
            EmptySubscription.complete(c0);
            return;
        }
        FlowableZip.ZipCoordinator flowableZip$ZipCoordinator0 = new FlowableZip.ZipCoordinator(c0, this.e, v, this.f, this.g);
        c0.onSubscribe(flowableZip$ZipCoordinator0);
        flowableZip$ZipCoordinator0.subscribe(arr_b, v);
    }
}

