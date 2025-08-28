package net.daum.android.cafe;

import Dc.c;
import Dc.h;
import Ic.a;
import Ic.d;
import Ic.e;
import Ic.f;
import Ic.g;
import net.daum.android.cafe.v5.domain.feature.OtableProfileSuspendFeature;
import net.daum.android.cafe.v5.domain.usecase.block.DefaultCheckBlockedProfileUseCase;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel;

public final class d0 implements net.daum.android.cafe.v5.presentation.screen.otable.comment.d0 {
    public final g0 a;

    public d0(g0 g00) {
        super();
        this.a = g00;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.d0
    public OtableCommentsViewModel create(long v, String s) {
        e e0 = new e(((h)this.a.b.m.get()));
        this.a.b.getClass();
        f f0 = new f(((h)this.a.b.m.get()));
        this.a.b.getClass();
        a a0 = new a(((h)this.a.b.m.get()));
        this.a.b.getClass();
        d d0 = new d(((h)this.a.b.m.get()));
        this.a.b.getClass();
        g g0 = new g(((h)this.a.b.m.get()));
        this.a.b.getClass();
        net.daum.android.cafe.v5.domain.usecase.block.g g1 = new net.daum.android.cafe.v5.domain.usecase.block.g(((h)this.a.b.m.get()));
        net.daum.android.cafe.v5.domain.usecase.block.h h0 = this.a.b.f();
        this.a.b.getClass();
        DefaultCheckBlockedProfileUseCase defaultCheckBlockedProfileUseCase0 = new DefaultCheckBlockedProfileUseCase(((h)this.a.b.m.get()));
        this.a.b.getClass();
        net.daum.android.cafe.v5.domain.usecase.readunread.f f1 = new net.daum.android.cafe.v5.domain.usecase.readunread.f(((c)this.a.b.f.get()));
        this.a.b.getClass();
        net.daum.android.cafe.v5.domain.usecase.readunread.d d1 = new net.daum.android.cafe.v5.domain.usecase.readunread.d(((c)this.a.b.f.get()));
        Object object0 = this.a.b.A0.get();
        Object object1 = this.a.a.L.get();
        return new OtableCommentsViewModel(this.a.b.a, e0, f0, a0, d0, g0, g1, h0, defaultCheckBlockedProfileUseCase0, f1, d1, ((OtableProfileSuspendFeature)object0), ((Qc.e)object1), v, s);
    }
}

