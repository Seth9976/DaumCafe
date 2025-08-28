package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import U7.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

public final class k implements a {
    public final int b;
    public final CafeStateViewModel c;
    public final Object d;

    public k(CafeStateViewModel cafeStateViewModel0, Object object0, int v) {
        this.b = v;
        this.c = cafeStateViewModel0;
        this.d = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b == 0 ? OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.invokeSuspend$lambda$0(((l)this.c), ((ArrayList)this.d)) : OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.invokeSuspend$lambda$0(((s)this.c), ((LinkedHashMap)this.d));
    }
}

