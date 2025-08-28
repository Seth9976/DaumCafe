package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import U7.a;
import java.util.List;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.s;

public final class i implements a {
    public final int b;
    public final List c;
    public final CafeStateViewModel d;
    public final s e;

    public i(CafeStateViewModel cafeStateViewModel0, List list0, s s0, int v) {
        this.b = v;
        this.d = cafeStateViewModel0;
        this.c = list0;
        this.e = s0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b == 0 ? OcafeTableCategoryViewModel.fetchMorePage.1.invokeSuspend$lambda$0(((l)this.d), this.c, ((w)this.e)) : OcafeTableRankingViewModel.fetchMorePage.1.invokeSuspend$lambda$1(((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.s)this.d), this.c, ((x)this.e));
    }
}

