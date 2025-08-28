package com.google.firebase.crashlytics.internal.common;

import I5.g;
import N4.i;
import N4.j;
import N4.m;
import com.google.firebase.crashlytics.internal.settings.f;
import java.util.concurrent.Executor;

public final class r implements i {
    public final Executor b;
    public final String c;
    public final s d;

    public r(s s0, Executor executor0, String s1) {
        super();
        this.d = s0;
        this.b = executor0;
        this.c = s1;
    }

    public j then(f f0) {
        String s = null;
        if(f0 == null) {
            g.getLogger().w("Received null app settings, cannot send reports at crash time.");
            return m.forResult(null);
        }
        j j0 = B.b(this.d.g);
        b0 b00 = this.d.g.m;
        if(this.d.f) {
            s = this.c;
        }
        return m.whenAll(new j[]{j0, b00.sendReports(this.b, s)});
    }

    @Override  // N4.i
    public j then(Object object0) {
        return this.then(((f)object0));
    }
}

