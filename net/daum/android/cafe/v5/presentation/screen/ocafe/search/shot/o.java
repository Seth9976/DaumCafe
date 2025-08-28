package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.presentation.screen.composable.util.l;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;

public final class o implements b {
    public final e b;
    public final e c;
    public final e d;

    public o(e e0, e e1, e e2) {
        super();
        this.b = e0;
        this.c = e1;
        this.d = e2;
    }

    public static b create(e e0, e e1, e e2) {
        return new o(e0, e1, e2);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OcafeSearchShotFragment)object0));
    }

    public void injectMembers(OcafeSearchShotFragment ocafeSearchShotFragment0) {
        o.injectNavigator(ocafeSearchShotFragment0, ((l)this.b.get()));
        o.injectUserStatusEventCollector(ocafeSearchShotFragment0, ((y)this.c.get()));
        o.injectOcafeUserStatusController(ocafeSearchShotFragment0, ((OcafeUserStatusController)this.d.get()));
    }

    public static void injectNavigator(OcafeSearchShotFragment ocafeSearchShotFragment0, l l0) {
        ocafeSearchShotFragment0.navigator = l0;
    }

    public static void injectOcafeUserStatusController(OcafeSearchShotFragment ocafeSearchShotFragment0, OcafeUserStatusController ocafeUserStatusController0) {
        ocafeSearchShotFragment0.ocafeUserStatusController = ocafeUserStatusController0;
    }

    public static void injectUserStatusEventCollector(OcafeSearchShotFragment ocafeSearchShotFragment0, y y0) {
        ocafeSearchShotFragment0.userStatusEventCollector = y0;
    }
}

