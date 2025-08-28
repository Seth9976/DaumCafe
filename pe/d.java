package pe;

import F7.a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import retrofit2.d0;
import retrofit2.h;
import v7.A;
import v7.H;

public final class d extends A {
    public final int b;
    public final h c;

    public d(h h0, int v) {
        this.b = v;
        super();
        this.c = h0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        boolean z;
        if(this.b != 0) {
            h h1 = this.c.clone();
            e e0 = new e(h1);
            h0.onSubscribe(e0);
            if(!e0.isDisposed()) {
                try {
                    z = false;
                    d0 d00 = h1.execute();
                    if(!e0.isDisposed()) {
                        h0.onNext(d00);
                    }
                }
                catch(Throwable throwable0) {
                    goto label_17;
                }
                if(!e0.isDisposed()) {
                    try {
                        h0.onComplete();
                        return;
                    }
                    catch(Throwable throwable0) {
                        z = true;
                    }
                label_17:
                    c.throwIfFatal(throwable0);
                    if(z) {
                        a.onError(throwable0);
                        return;
                    }
                    if(!e0.isDisposed()) {
                        try {
                            h0.onError(throwable0);
                            return;
                        }
                        catch(Throwable throwable1) {
                            c.throwIfFatal(throwable1);
                            a.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
                        }
                    }
                }
            }
            return;
        }
        h h2 = this.c.clone();
        pe.c c0 = new pe.c(h2, h0);
        h0.onSubscribe(c0);
        if(!c0.isDisposed()) {
            h2.enqueue(c0);
        }
    }
}

