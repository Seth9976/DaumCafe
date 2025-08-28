package net.daum.android.cafe;

import Dc.h;
import Kc.c;
import Kc.e;
import Kc.j;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.details.m;

public final class e0 implements m {
    public final g0 a;

    public e0(g0 g00) {
        super();
        this.a = g00;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.details.m
    public OtableDetailsViewModel create(long v) {
        this.a.b.getClass();
        e e0 = new e(((h)this.a.b.m.get()));
        this.a.b.getClass();
        j j0 = new j(((h)this.a.b.m.get()));
        this.a.b.getClass();
        return new OtableDetailsViewModel(e0, j0, new c(((h)this.a.b.m.get())), ((Qc.c)this.a.a.D.get()), ((OcafeUserStatusController)this.a.a.w.get()), v);
    }
}

