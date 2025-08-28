package net.daum.android.cafe.v5.presentation.screen.ocafe;

import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.data.repository.x;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.profileguide.b;

public final class i implements b {
    public final OcafeMainFragment a;

    public i(OcafeMainFragment ocafeMainFragment0) {
        super();
        this.a = ocafeMainFragment0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.main.profileguide.b
    public void onClickCreateLater() {
        this.a.q().setCreateProfileLater();
        CafeBaseFragment.clickCode$default(this.a, Layer.popup_later_btn, null, null, null, 14, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.main.profileguide.b
    public void onClickCreateProfile() {
        T.checkPublicProfile$default(this.a.getOcafeUserStatusController(), new x(false, null, null, null, 14, null), null, 2, null);
        CafeBaseFragment.clickCode$default(this.a, Layer.popup_profile_btn, null, null, null, 14, null);
    }
}

