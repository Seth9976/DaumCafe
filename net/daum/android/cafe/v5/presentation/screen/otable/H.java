package net.daum.android.cafe.v5.presentation.screen.otable;

import Jc.a;
import Jc.c;
import Jc.d;
import dagger.internal.b;
import dagger.internal.e;
import net.daum.android.cafe.v5.domain.feature.i;
import net.daum.android.cafe.v5.domain.usecase.user.GetUserSideMenuUseCase;

public final class h implements b {
    public final e a;
    public final e b;
    public final e c;
    public final e d;
    public final e e;
    public final e f;
    public final e g;

    public h(e e0, e e1, e e2, e e3, e e4, e e5, e e6) {
        super();
        this.a = e0;
        this.b = e1;
        this.c = e2;
        this.d = e3;
        this.e = e4;
        this.f = e5;
        this.g = e6;
    }

    public static h create(e e0, e e1, e e2, e e3, e e4, e e5, e e6) {
        return new h(e0, e1, e2, e3, e4, e5, e6);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public OcafeFavoriteViewModel get() {
        OcafeFavoriteViewModel ocafeFavoriteViewModel0 = h.newInstance(((a)this.a.get()), ((c)this.b.get()), ((Jc.b)this.c.get()), ((d)this.d.get()), ((GetUserSideMenuUseCase)this.e.get()), ((i)this.f.get()));
        l.injectFavoriteStateEventBus(ocafeFavoriteViewModel0, ((Qc.d)this.g.get()));
        return ocafeFavoriteViewModel0;
    }

    public static OcafeFavoriteViewModel newInstance(a a0, c c0, Jc.b b0, d d0, GetUserSideMenuUseCase getUserSideMenuUseCase0, i i0) {
        return new OcafeFavoriteViewModel(a0, c0, b0, d0, getUserSideMenuUseCase0, i0);
    }
}

