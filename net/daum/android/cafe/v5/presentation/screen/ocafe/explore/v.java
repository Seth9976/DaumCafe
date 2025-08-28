package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import U7.a;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.presentation.model.OtableCategoryList;

public final class v implements a {
    public final int b;
    public final OcafeTableExploreViewModel c;

    public v(OcafeTableExploreViewModel ocafeTableExploreViewModel0, int v) {
        this.b = v;
        this.c = ocafeTableExploreViewModel0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            return (Integer)this.c.r.get("category_id");
        }
        h h0 = this.c.s.invoke();
        h h1 = this.c.ignoreCommonError(h0);
        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreViewModel.fetchTableCategories.1.1 ocafeTableExploreViewModel$fetchTableCategories$1$10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreViewModel.fetchTableCategories.1.1(OtableCategoryList.Companion);
        return this.c.mapData(h1, ocafeTableExploreViewModel$fetchTableCategories$1$10);
    }
}

