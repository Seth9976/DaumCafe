package com.google.firebase.sessions;

import Bd.g;
import c3.d;
import c3.h;
import c6.c;
import f3.F;
import f3.G;
import kotlin.jvm.internal.A;

public final class l implements m {
    public static final k Companion;
    public final c a;

    static {
        l.Companion = new k(null);
    }

    public l(c c0) {
        A.checkNotNullParameter(c0, "transportFactoryProvider");
        super();
        this.a = c0;
    }

    @Override  // com.google.firebase.sessions.m
    public void log(C c0) {
        A.checkNotNullParameter(c0, "sessionEvent");
        h h0 = (h)this.a.get();
        c3.c c1 = c3.c.of("json");
        g g0 = new g(this, 18);
        ((G)((F)h0).getTransport("FIREBASE_APPQUALITY_SESSION", C.class, c1, g0)).send(d.ofData(c0));
    }
}

