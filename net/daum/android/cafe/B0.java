package net.daum.android.cafe;

import Dc.h;
import cc.d;
import net.daum.android.cafe.v5.domain.usecase.home.c;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.g;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.l;

public final class b0 implements g {
    public final g0 a;

    public b0(g0 g00) {
        super();
        this.a = g00;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.g
    public l create(int v) {
        d d0 = this.a.b.b();
        this.a.b.getClass();
        c c0 = new c(((h)this.a.b.m.get()));
        this.a.b.getClass();
        return new l(d0, c0, new net.daum.android.cafe.v5.domain.usecase.home.d(((h)this.a.b.m.get())), v);
    }
}

