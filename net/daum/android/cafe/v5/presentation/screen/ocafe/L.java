package net.daum.android.cafe.v5.presentation.screen.ocafe;

import Qc.d;
import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.homemain.HomeMainTooltip;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;

public final class l implements b {
    public final e b;
    public final e c;
    public final e d;
    public final e e;

    public l(e e0, e e1, e e2, e e3) {
        super();
        this.b = e0;
        this.c = e1;
        this.d = e2;
        this.e = e3;
    }

    public static b create(e e0, e e1, e e2, e e3) {
        return new l(e0, e1, e2, e3);
    }

    public static void injectFavoriteStateEventBus(OcafeMainFragment ocafeMainFragment0, d d0) {
        ocafeMainFragment0.favoriteStateEventBus = d0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OcafeMainFragment)object0));
    }

    public void injectMembers(OcafeMainFragment ocafeMainFragment0) {
        l.injectPostUpdateEventBus(ocafeMainFragment0, ((Qc.e)this.b.get()));
        l.injectFavoriteStateEventBus(ocafeMainFragment0, ((d)this.c.get()));
        l.injectOcafeUserStatusController(ocafeMainFragment0, ((OcafeUserStatusController)this.d.get()));
        l.injectTooltip(ocafeMainFragment0, ((HomeMainTooltip)this.e.get()));
    }

    public static void injectOcafeUserStatusController(OcafeMainFragment ocafeMainFragment0, OcafeUserStatusController ocafeUserStatusController0) {
        ocafeMainFragment0.ocafeUserStatusController = ocafeUserStatusController0;
    }

    public static void injectPostUpdateEventBus(OcafeMainFragment ocafeMainFragment0, Qc.e e0) {
        ocafeMainFragment0.postUpdateEventBus = e0;
    }

    public static void injectTooltip(OcafeMainFragment ocafeMainFragment0, HomeMainTooltip homeMainTooltip0) {
        ocafeMainFragment0.tooltip = homeMainTooltip0;
    }
}

