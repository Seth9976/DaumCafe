package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.internal.disposables.EmptyDisposable;
import v7.A;
import v7.F;
import v7.H;

public final class o4 extends A {
    public final F[] b;
    public final Iterable c;
    public final o d;
    public final int e;
    public final boolean f;

    public o4(F[] arr_f, Iterable iterable0, o o0, int v, boolean z) {
        super();
        this.b = arr_f;
        this.c = iterable0;
        this.d = o0;
        this.e = v;
        this.f = z;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        int v;
        F[] arr_f = this.b;
        if(arr_f == null) {
            arr_f = new F[8];
            v = 0;
            for(Object object0: this.c) {
                if(v == arr_f.length) {
                    F[] arr_f1 = new F[(v >> 2) + v];
                    System.arraycopy(arr_f, 0, arr_f1, 0, v);
                    arr_f = arr_f1;
                }
                arr_f[v] = (F)object0;
                ++v;
            }
        }
        else {
            v = arr_f.length;
        }
        if(v == 0) {
            EmptyDisposable.complete(h0);
            return;
        }
        new ObservableZip.ZipCoordinator(h0, this.d, v, this.f).subscribe(arr_f, this.e);
    }
}

