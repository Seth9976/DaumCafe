package com.google.firebase.crashlytics.internal.common;

import I5.g;
import N4.i;
import N4.j;
import N4.m;
import com.google.firebase.crashlytics.internal.settings.f;
import java.util.concurrent.Executor;

public final class u implements i {
    public final Executor b;
    public final v c;

    public u(v v0, Executor executor0) {
        super();
        this.c = v0;
        this.b = executor0;
    }

    public j then(f f0) {
        if(f0 == null) {
            g.getLogger().w("Received null app settings at app startup. Cannot send cached reports");
            return m.forResult(null);
        }
        B.b(this.c.c.c);
        this.c.c.c.m.sendReports(this.b);
        this.c.c.c.r.trySetResult(null);
        return m.forResult(null);
    }

    @Override  // N4.i
    public j then(Object object0) {
        return this.then(((f)object0));
    }
}

