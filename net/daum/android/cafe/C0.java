package net.daum.android.cafe;

import Dc.h;
import net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature;
import net.daum.android.cafe.v5.domain.usecase.a;
import net.daum.android.cafe.v5.domain.usecase.j;
import net.daum.android.cafe.v5.domain.usecase.post.e;
import net.daum.android.cafe.v5.domain.usecase.shot.GetSuggestShotQueriesUseCase;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.r;

public final class c0 implements r {
    public final g0 a;

    public c0(g0 g00) {
        super();
        this.a = g00;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.shot.r
    public OtableAddShotViewModel create(long v, String s) {
        this.a.b.getClass();
        e e0 = new e(((h)this.a.b.m.get()));
        this.a.b.getClass();
        j j0 = new j(((h)this.a.b.m.get()));
        this.a.b.getClass();
        SuggestShotQueriesFeature suggestShotQueriesFeature0 = new SuggestShotQueriesFeature(new GetSuggestShotQueriesUseCase(((Dc.j)this.a.b.Q.get())));
        this.a.b.getClass();
        return new OtableAddShotViewModel(e0, j0, suggestShotQueriesFeature0, new a(((h)this.a.b.m.get())), v, s);
    }
}

