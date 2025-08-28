package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.presentation.screen.composable.util.l;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;

public final class q implements b {
    public final e b;
    public final e c;
    public final e d;

    public q(e e0, e e1, e e2) {
        super();
        this.b = e0;
        this.c = e1;
        this.d = e2;
    }

    public static b create(e e0, e e1, e e2) {
        return new q(e0, e1, e2);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OcafeTableExploreFragment)object0));
    }

    public void injectMembers(OcafeTableExploreFragment ocafeTableExploreFragment0) {
        q.injectNavigator(ocafeTableExploreFragment0, ((l)this.b.get()));
        q.injectUserStatusEventCollector(ocafeTableExploreFragment0, ((y)this.c.get()));
        q.injectOcafeUserStatusController(ocafeTableExploreFragment0, ((OcafeUserStatusController)this.d.get()));
    }

    public static void injectNavigator(OcafeTableExploreFragment ocafeTableExploreFragment0, l l0) {
        ocafeTableExploreFragment0.navigator = l0;
    }

    public static void injectOcafeUserStatusController(OcafeTableExploreFragment ocafeTableExploreFragment0, OcafeUserStatusController ocafeUserStatusController0) {
        ocafeTableExploreFragment0.ocafeUserStatusController = ocafeUserStatusController0;
    }

    public static void injectUserStatusEventCollector(OcafeTableExploreFragment ocafeTableExploreFragment0, y y0) {
        ocafeTableExploreFragment0.userStatusEventCollector = y0;
    }
}

