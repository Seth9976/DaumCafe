package io.reactivex.internal.operators.maybe;

import A7.o;
import v7.q;
import v7.t;
import v7.w;

public final class c1 extends q {
    public final w[] b;
    public final o c;

    public c1(w[] arr_w, o o0) {
        super();
        this.b = arr_w;
        this.c = o0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        w[] arr_w = this.b;
        if(arr_w.length == 1) {
            ((q)arr_w[0]).subscribe(new u0(t0, new b1(this)));
            return;
        }
        MaybeZipArray.ZipCoordinator maybeZipArray$ZipCoordinator0 = new MaybeZipArray.ZipCoordinator(t0, arr_w.length, this.c);
        t0.onSubscribe(maybeZipArray$ZipCoordinator0);
        for(int v = 0; true; ++v) {
            if(v >= arr_w.length || maybeZipArray$ZipCoordinator0.isDisposed()) {
                return;
            }
            w w0 = arr_w[v];
            if(w0 == null) {
                maybeZipArray$ZipCoordinator0.innerError(new NullPointerException("One of the sources is null"), v);
                return;
            }
            ((q)w0).subscribe(maybeZipArray$ZipCoordinator0.observers[v]);
        }
    }
}

