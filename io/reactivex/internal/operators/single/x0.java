package io.reactivex.internal.operators.single;

import A7.o;
import v7.N;
import v7.Q;
import v7.U;

public final class x0 extends N {
    public final U[] b;
    public final o c;

    public x0(U[] arr_u, o o0) {
        super();
        this.b = arr_u;
        this.c = o0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        U[] arr_u = this.b;
        if(arr_u.length == 1) {
            arr_u[0].subscribe(new g0(q0, new w0(this)));
            return;
        }
        SingleZipArray.ZipCoordinator singleZipArray$ZipCoordinator0 = new SingleZipArray.ZipCoordinator(q0, arr_u.length, this.c);
        q0.onSubscribe(singleZipArray$ZipCoordinator0);
        for(int v = 0; true; ++v) {
            if(v >= arr_u.length || singleZipArray$ZipCoordinator0.isDisposed()) {
                return;
            }
            U u0 = arr_u[v];
            if(u0 == null) {
                singleZipArray$ZipCoordinator0.innerError(new NullPointerException("One of the sources is null"), v);
                return;
            }
            u0.subscribe(singleZipArray$ZipCoordinator0.observers[v]);
        }
    }
}

