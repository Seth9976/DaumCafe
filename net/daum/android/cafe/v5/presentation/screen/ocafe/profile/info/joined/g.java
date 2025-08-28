package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined;

import U7.a;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;

public final class g implements a {
    public final OcafeProfileJoinedTablesViewModel b;
    public final OcafeProfileLookupModel c;

    public g(OcafeProfileJoinedTablesViewModel ocafeProfileJoinedTablesViewModel0, OcafeProfileLookupModel ocafeProfileLookupModel0) {
        super();
        this.b = ocafeProfileJoinedTablesViewModel0;
        this.c = ocafeProfileLookupModel0;
    }

    @Override  // U7.a
    public final Object invoke() {
        h h0 = this.b.r.invoke(this.c.getProfileId());
        h h1 = this.b.ignoreCommonError(h0);
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.1 ocafeProfileJoinedTablesViewModel$fetchJoinedTables$1$10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.1(null);
        h h2 = this.b.mapData(h1, ocafeProfileJoinedTablesViewModel$fetchJoinedTables$1$10);
        i i0 = new i(20);
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.3 ocafeProfileJoinedTablesViewModel$fetchJoinedTables$1$30 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.3(null);
        return this.b.mapToErrorIfSuccess(h2, i0, ocafeProfileJoinedTablesViewModel$fetchJoinedTables$1$30);
    }
}

