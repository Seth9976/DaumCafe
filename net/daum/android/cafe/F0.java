package net.daum.android.cafe;

import Dc.g;
import Dc.h;
import Fc.a;
import net.daum.android.cafe.v5.data.repository.V;
import net.daum.android.cafe.v5.domain.usecase.home.b;
import net.daum.android.cafe.v5.domain.usecase.user.u;
import net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.home.q;

public final class f0 implements q {
    public final g0 a;

    public f0(g0 g00) {
        super();
        this.a = g00;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.home.q
    public OtableHomeViewModel create(long v) {
        b b0 = new b(((h)this.a.b.m.get()));
        this.a.b.getClass();
        u u0 = new u(((h)this.a.b.m.get()));
        this.a.b.getClass();
        a a0 = new a(((g)this.a.b.O.get()));
        this.a.b.getClass();
        Fc.b b1 = new Fc.b(((g)this.a.b.O.get()));
        this.a.b.getClass();
        net.daum.android.cafe.v5.domain.usecase.home.a a1 = new net.daum.android.cafe.v5.domain.usecase.home.a(((g)this.a.b.O.get()));
        Object object0 = this.a.a.j.get();
        return new OtableHomeViewModel(this.a.b.a, b0, u0, a0, b1, a1, ((V)object0), v);
    }
}

