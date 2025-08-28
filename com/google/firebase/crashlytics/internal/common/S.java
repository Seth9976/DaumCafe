package com.google.firebase.crashlytics.internal.common;

import I5.g;
import N4.j;
import N4.m;
import com.google.firebase.crashlytics.internal.settings.k;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final class s implements Callable {
    public final long b;
    public final Throwable c;
    public final Thread d;
    public final k e;
    public final boolean f;
    public final B g;

    public s(B b0, long v, Throwable throwable0, Thread thread0, k k0, boolean z) {
        super();
        this.g = b0;
        this.b = v;
        this.c = throwable0;
        this.d = thread0;
        this.e = k0;
        this.f = z;
    }

    public j call() {
        long v = this.b;
        B b0 = this.g;
        String s = b0.f();
        if(s == null) {
            g.getLogger().e("Tried to write a fatal exception while no session was open.");
            return m.forResult(null);
        }
        b0.c.create();
        b0.m.persistFatalEvent(this.c, this.d, s, v / 1000L);
        b0.d(v);
        k k0 = this.e;
        b0.c(false, k0);
        B.a(b0, new h(b0.f).toString(), Boolean.valueOf(this.f));
        if(!b0.b.isAutomaticDataCollectionEnabled()) {
            return m.forResult(null);
        }
        Executor executor0 = b0.e.getExecutor();
        return ((com.google.firebase.crashlytics.internal.settings.h)k0).getSettingsAsync().onSuccessTask(executor0, new r(this, executor0, s));
    }

    @Override
    public Object call() {
        return this.call();
    }
}

