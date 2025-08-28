package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked;

import U7.a;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;

public final class e implements a {
    public final OcafeProfileBlockedViewModel b;

    public e(OcafeProfileBlockedViewModel ocafeProfileBlockedViewModel0) {
        super();
        this.b = ocafeProfileBlockedViewModel0;
    }

    @Override  // U7.a
    public final Object invoke() {
        h h0 = this.b.r.invoke();
        h h1 = this.b.ignoreCommonError(h0);
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.1.1 ocafeProfileBlockedViewModel$fetchBlockedProfiles$1$10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.1.1(j.Companion);
        h h2 = this.b.mapData(h1, ocafeProfileBlockedViewModel$fetchBlockedProfiles$1$10);
        i i0 = new i(16);
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.1.3 ocafeProfileBlockedViewModel$fetchBlockedProfiles$1$30 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.1.3(null);
        return this.b.mapToErrorIfSuccess(h2, i0, ocafeProfileBlockedViewModel$fetchBlockedProfiles$1$30);
    }
}

