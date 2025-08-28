package net.daum.android.cafe.v5.presentation.screen.otable.details;

import Mc.j;
import dagger.internal.e;
import h7.b;

public final class u implements b {
    public final e b;

    public u(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new u(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OtableSuspendProfileListFragment)object0));
    }

    public void injectMembers(OtableSuspendProfileListFragment otableSuspendProfileListFragment0) {
        u.injectProfileUpdateEventBus(otableSuspendProfileListFragment0, ((j)this.b.get()));
    }

    public static void injectProfileUpdateEventBus(OtableSuspendProfileListFragment otableSuspendProfileListFragment0, j j0) {
        otableSuspendProfileListFragment0.profileUpdateEventBus = j0;
    }
}

