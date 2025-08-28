package com.google.common.util.concurrent;

import com.google.common.base.c0;
import com.google.common.base.j0;
import com.google.common.collect.m1;
import com.google.common.collect.p3;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class x0 {
    public final AtomicReference a;
    public final ClosingFuture.CloseableList b;
    public final N0 c;
    public static final Logger d;

    static {
        x0.d = Logger.getLogger(x0.class.getName());
    }

    public x0(l1 l10) {
        super();
        this.a = new AtomicReference(ClosingFuture.State.OPEN);
        this.b = new ClosingFuture.CloseableList(null);
        this.c = N0.from(l10);
    }

    public x0(Executor executor0) {
        super();
        this.a = new AtomicReference(ClosingFuture.State.OPEN);
        this.b = new ClosingFuture.CloseableList(null);
        j0.checkNotNull(null);
        I1 i10 = new I1(new H(this));
        executor0.execute(i10);
        this.c = i10;
    }

    public x0(Executor executor0, int v) {
        super();
        this.a = new AtomicReference(ClosingFuture.State.OPEN);
        this.b = new ClosingFuture.CloseableList(null);
        j0.checkNotNull(null);
        I1 i10 = I1.n(new I(this));
        executor0.execute(i10);
        this.c = i10;
    }

    public final void a(ClosingFuture.CloseableList closingFuture$CloseableList0) {
        j0.checkState(this.d(ClosingFuture.State.OPEN, ClosingFuture.State.SUBSUMED), "Expected state to be %s, but it was %s", ClosingFuture.State.OPEN, ClosingFuture.State.SUBSUMED);
        closingFuture$CloseableList0.add(this.b, x1.directExecutor());
    }

    public final void b() {
        x0.d.log(Level.FINER, "closing {0}", this);
        this.b.close();
    }

    public static void c(Closeable closeable0, Executor executor0) {
        if(closeable0 == null) {
            return;
        }
        try {
            executor0.execute(new E(closeable0));
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            Level level0 = Level.WARNING;
            Logger logger0 = x0.d;
            if(logger0.isLoggable(level0)) {
                logger0.log(level0, String.format("while submitting close to %s; will close inline", executor0), rejectedExecutionException0);
            }
            x0.c(closeable0, x1.directExecutor());
        }
    }

    public boolean cancel(boolean z) {
        x0.d.log(Level.FINER, "cancelling {0}", this);
        boolean z1 = this.c.cancel(z);
        if(z1) {
            this.b();
        }
        return z1;
    }

    public x0 catching(Class class0, T t0, Executor executor0) {
        j0.checkNotNull(t0);
        M m0 = new M(this);
        x0 x00 = new x0(this.c.catchingAsync(class0, m0, executor0));
        this.a(x00.b);
        return x00;
    }

    public x0 catchingAsync(Class class0, Q q0, Executor executor0) {
        j0.checkNotNull(q0);
        N n0 = new N(this, q0);
        x0 x00 = new x0(this.c.catchingAsync(class0, n0, executor0));
        this.a(x00.b);
        return x00;
    }

    public final boolean d(ClosingFuture.State closingFuture$State0, ClosingFuture.State closingFuture$State1) {
        do {
            AtomicReference atomicReference0 = this.a;
            if(atomicReference0.compareAndSet(closingFuture$State0, closingFuture$State1)) {
                return true;
            }
        }
        while(atomicReference0.get() == closingFuture$State0);
        return false;
    }

    @Deprecated
    public static x0 eventuallyClosing(l1 l10, Executor executor0) {
        j0.checkNotNull(executor0);
        x0 x00 = new x0(b1.nonCancellationPropagating(l10));
        b1.addCallback(l10, new G(x00, executor0), x1.directExecutor());
        return x00;
    }

    @Override
    public final void finalize() {
        if(((ClosingFuture.State)this.a.get()).equals(ClosingFuture.State.OPEN)) {
            x0.d.log(Level.SEVERE, "Uh oh! An open ClosingFuture has leaked and will close: {0}", this);
            this.finishToFuture();
        }
    }

    public N0 finishToFuture() {
        boolean z = this.d(ClosingFuture.State.OPEN, ClosingFuture.State.WILL_CLOSE);
        N0 n00 = this.c;
        if(z) {
            x0.d.log(Level.FINER, "will close {0}", this);
            n00.addListener(new O(this), x1.directExecutor());
            return n00;
        }
        switch(F.a[((ClosingFuture.State)this.a.get()).ordinal()]) {
            case 1: {
                throw new IllegalStateException("Cannot call finishToFuture() after deriving another step");
            }
            case 2: {
                throw new IllegalStateException("Cannot call finishToFuture() after calling finishToValueAndCloser()");
            }
            case 3: 
            case 4: 
            case 5: {
                throw new IllegalStateException("Cannot call finishToFuture() twice");
            }
            case 6: {
                throw new AssertionError();
            }
            default: {
                return n00;
            }
        }
    }

    public void finishToValueAndCloser(w0 w00, Executor executor0) {
        j0.checkNotNull(w00);
        if(!this.d(ClosingFuture.State.OPEN, ClosingFuture.State.WILL_CREATE_VALUE_AND_CLOSER)) {
            AtomicReference atomicReference0 = this.a;
            switch(F.a[((ClosingFuture.State)atomicReference0.get()).ordinal()]) {
                case 1: {
                    throw new IllegalStateException("Cannot call finishToValueAndCloser() after deriving another step");
                }
                case 2: {
                    throw new IllegalStateException("Cannot call finishToValueAndCloser() twice");
                }
                case 3: 
                case 4: 
                case 5: {
                    throw new IllegalStateException("Cannot call finishToValueAndCloser() after calling finishToFuture()");
                }
                default: {
                    throw new AssertionError(atomicReference0);
                }
            }
        }
        D d0 = new D(this);
        this.c.addListener(d0, executor0);
    }

    public static x0 from(l1 l10) {
        return new x0(l10);
    }

    public l1 statusFuture() {
        com.google.common.base.Q q0 = com.google.common.base.T.constant(null);
        return b1.nonCancellationPropagating(this.c.transform(q0, x1.directExecutor()));
    }

    public static x0 submit(S s0, Executor executor0) {
        return new x0(executor0);
    }

    public static x0 submitAsync(P p0, Executor executor0) {
        return new x0(executor0, 0);
    }

    @Override
    public String toString() {
        return c0.toStringHelper(this).add("state", this.a.get()).addValue(this.c).toString();
    }

    public x0 transform(T t0, Executor executor0) {
        j0.checkNotNull(t0);
        J j0 = new J(this);
        x0 x00 = new x0(this.c.transformAsync(j0, executor0));
        this.a(x00.b);
        return x00;
    }

    public x0 transformAsync(Q q0, Executor executor0) {
        j0.checkNotNull(q0);
        K k0 = new K(this, q0);
        x0 x00 = new x0(this.c.transformAsync(k0, executor0));
        this.a(x00.b);
        return x00;
    }

    public static t0 whenAllComplete(x0 x00, x0[] arr_x0) {
        return x0.whenAllComplete(p3.asList(x00, arr_x0));
    }

    public static t0 whenAllComplete(Iterable iterable0) {
        return new t0(iterable0, false);
    }

    public static d0 whenAllSucceed(x0 x00, x0 x01) {
        return new d0(x00, x01);
    }

    public static i0 whenAllSucceed(x0 x00, x0 x01, x0 x02) {
        return new i0(x00, x01, x02);
    }

    public static n0 whenAllSucceed(x0 x00, x0 x01, x0 x02, x0 x03) {
        return new n0(x00, x01, x02, x03);
    }

    public static s0 whenAllSucceed(x0 x00, x0 x01, x0 x02, x0 x03, x0 x04) {
        return new s0(x00, x01, x02, x03, x04);
    }

    public static t0 whenAllSucceed(x0 x00, x0 x01, x0 x02, x0 x03, x0 x04, x0 x05, x0[] arr_x0) {
        return x0.whenAllSucceed(m1.of(x00, new x0[]{x01, x02, x03, x04, x05}).append(arr_x0));
    }

    public static t0 whenAllSucceed(Iterable iterable0) {
        return new t0(iterable0, true);
    }

    public static Q withoutCloser(B b0) {
        j0.checkNotNull(b0);
        return new L(b0);
    }
}

