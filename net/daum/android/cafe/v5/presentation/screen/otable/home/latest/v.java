package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import Qc.c;
import dagger.internal.e;
import h7.b;

public final class v implements b {
    public final e b;
    public final e c;

    public v(e e0, e e1) {
        super();
        this.b = e0;
        this.c = e1;
    }

    public static b create(e e0, e e1) {
        return new v(e0, e1);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OtableLatestPostFragment)object0));
    }

    public void injectMembers(OtableLatestPostFragment otableLatestPostFragment0) {
        v.injectPostUpdateEventBus(otableLatestPostFragment0, ((Qc.e)this.b.get()));
        v.injectOtableEventBus(otableLatestPostFragment0, ((c)this.c.get()));
    }

    public static void injectOtableEventBus(OtableLatestPostFragment otableLatestPostFragment0, c c0) {
        otableLatestPostFragment0.otableEventBus = c0;
    }

    public static void injectPostUpdateEventBus(OtableLatestPostFragment otableLatestPostFragment0, Qc.e e0) {
        otableLatestPostFragment0.postUpdateEventBus = e0;
    }
}

