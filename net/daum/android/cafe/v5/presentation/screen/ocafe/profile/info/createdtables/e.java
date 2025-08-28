package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables;

import U7.a;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.presentation.model.CreatedTablesResponse;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;

public final class e implements a {
    public final OcafeProfileCreatedTablesViewModel b;

    public e(OcafeProfileCreatedTablesViewModel ocafeProfileCreatedTablesViewModel0) {
        super();
        this.b = ocafeProfileCreatedTablesViewModel0;
    }

    @Override  // U7.a
    public final Object invoke() {
        h h0 = this.b.r.invoke();
        h h1 = this.b.ignoreCommonError(h0);
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.1.1 ocafeProfileCreatedTablesViewModel$fetchCreatedTables$1$10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.1.1(CreatedTablesResponse.Companion);
        h h2 = this.b.mapData(h1, ocafeProfileCreatedTablesViewModel$fetchCreatedTables$1$10);
        i i0 = new i(18);
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.1.3 ocafeProfileCreatedTablesViewModel$fetchCreatedTables$1$30 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.1.3(null);
        return this.b.mapToErrorIfSuccess(h2, i0, ocafeProfileCreatedTablesViewModel$fetchCreatedTables$1$30);
    }
}

