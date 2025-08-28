package io.reactivex.internal.schedulers;

import B7.b;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import v7.L;

public final class a extends L {
    public final b b;
    public final io.reactivex.disposables.a c;
    public final b d;
    public final c e;
    public volatile boolean f;

    public a(c c0) {
        super();
        this.e = c0;
        b b0 = new b();
        this.b = b0;
        io.reactivex.disposables.a a0 = new io.reactivex.disposables.a();
        this.c = a0;
        b b1 = new b();
        this.d = b1;
        b1.add(b0);
        b1.add(a0);
    }

    @Override  // v7.L
    public void dispose() {
        if(!this.f) {
            this.f = true;
            this.d.dispose();
        }
    }

    @Override  // v7.L
    public boolean isDisposed() {
        return this.f;
    }

    @Override  // v7.L
    public io.reactivex.disposables.b schedule(Runnable runnable0) {
        return this.f ? EmptyDisposable.INSTANCE : this.e.scheduleActual(runnable0, 0L, TimeUnit.MILLISECONDS, this.b);
    }

    @Override  // v7.L
    public io.reactivex.disposables.b schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        return this.f ? EmptyDisposable.INSTANCE : this.e.scheduleActual(runnable0, v, timeUnit0, this.c);
    }
}

