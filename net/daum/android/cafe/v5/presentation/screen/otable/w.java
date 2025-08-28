package net.daum.android.cafe.v5.presentation.screen.otable;

import Qc.c;
import android.os.Handler;
import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;

public final class w implements b {
    public final e b;
    public final e c;
    public final e d;
    public final e e;

    public w(e e0, e e1, e e2, e e3) {
        super();
        this.b = e0;
        this.c = e1;
        this.d = e2;
        this.e = e3;
    }

    public static b create(e e0, e e1, e e2, e e3) {
        return new w(e0, e1, e2, e3);
    }

    public static void injectHandler(OtableActivity otableActivity0, Handler handler0) {
        otableActivity0.handler = handler0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OtableActivity)object0));
    }

    public void injectMembers(OtableActivity otableActivity0) {
        w.injectHandler(otableActivity0, ((Handler)this.b.get()));
        w.injectOtableEventBus(otableActivity0, ((c)this.c.get()));
        w.injectOcafeFavoriteEventHandler(otableActivity0, ((OcafeFavoriteEventHandler)this.d.get()));
        w.injectUserStatusEventCollector(otableActivity0, ((y)this.e.get()));
    }

    public static void injectOcafeFavoriteEventHandler(OtableActivity otableActivity0, OcafeFavoriteEventHandler ocafeFavoriteEventHandler0) {
        otableActivity0.ocafeFavoriteEventHandler = ocafeFavoriteEventHandler0;
    }

    public static void injectOtableEventBus(OtableActivity otableActivity0, c c0) {
        otableActivity0.otableEventBus = c0;
    }

    public static void injectUserStatusEventCollector(OtableActivity otableActivity0, y y0) {
        otableActivity0.userStatusEventCollector = y0;
    }
}

