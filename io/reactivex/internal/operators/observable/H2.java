package io.reactivex.internal.operators.observable;

import C7.g;
import D7.a;
import io.reactivex.exceptions.c;
import io.reactivex.internal.util.h;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

public final class h2 extends a implements g, j2 {
    public final F b;
    public final AtomicReference c;
    public final g2 d;

    public h2(g2 g20, F f0, AtomicReference atomicReference0) {
        super();
        this.d = g20;
        this.b = f0;
        this.c = atomicReference0;
    }

    @Override  // D7.a
    public void connect(A7.g g0) {
        f2 f20;
        while(true) {
            AtomicReference atomicReference0 = this.c;
            f20 = (f2)atomicReference0.get();
            if(f20 != null && !f20.isDisposed()) {
                break;
            }
            f2 f21 = new f2(atomicReference0);
        label_4:
            if(atomicReference0.compareAndSet(f20, f21)) {
                f20 = f21;
                break;
            }
            if(atomicReference0.get() != f20) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_4;
        }
        boolean z = !f20.d.get() && f20.d.compareAndSet(false, true);
        try {
            g0.accept(f20);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            throw h.wrapOrThrow(throwable0);
        }
        if(z) {
            this.b.subscribe(f20);
        }
    }

    public static a create(F f0) {
        AtomicReference atomicReference0 = new AtomicReference();
        return F7.a.onAssembly(new h2(new g2(atomicReference0), f0, atomicReference0));
    }

    @Override  // io.reactivex.internal.operators.observable.j2
    public F publishSource() {
        return this.b;
    }

    @Override  // C7.g
    public F source() {
        return this.b;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        this.d.subscribe(h0);
    }
}

