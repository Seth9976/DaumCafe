package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import dagger.internal.e;
import h7.b;

public final class i implements b {
    public final e b;

    public i(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new i(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OtablePopularPostFragment)object0));
    }

    public void injectMembers(OtablePopularPostFragment otablePopularPostFragment0) {
        i.injectPostUpdateEventBus(otablePopularPostFragment0, ((Qc.e)this.b.get()));
    }

    public static void injectPostUpdateEventBus(OtablePopularPostFragment otablePopularPostFragment0, Qc.e e0) {
        otablePopularPostFragment0.postUpdateEventBus = e0;
    }
}

