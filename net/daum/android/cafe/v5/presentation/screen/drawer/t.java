package net.daum.android.cafe.v5.presentation.screen.drawer;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;

public final class t implements b {
    public final e b;

    public t(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new t(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OcafeDrawerFragment)object0));
    }

    public void injectMembers(OcafeDrawerFragment ocafeDrawerFragment0) {
        t.injectOcafeUserStatusController(ocafeDrawerFragment0, ((OcafeUserStatusController)this.b.get()));
    }

    public static void injectOcafeUserStatusController(OcafeDrawerFragment ocafeDrawerFragment0, OcafeUserStatusController ocafeUserStatusController0) {
        ocafeDrawerFragment0.ocafeUserStatusController = ocafeUserStatusController0;
    }
}

