package net.daum.android.cafe.v5.presentation.screen.otable;

import net.daum.android.cafe.v5.presentation.screen.ocafe.u;

public final class q implements u {
    public final OtableActivity a;

    public q(OtableActivity otableActivity0) {
        super();
        this.a = otableActivity0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.u
    public void onCancelCreateProfile() {
        this.a.getBinding().drawerLayout.closeDrawer(0x800005);
        OtableActivity.access$finishIfHomeNotFetched(this.a);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.u
    public void onCreatedPublicProfile(boolean z) {
        OtableActivity otableActivity0 = this.a;
        if(z) {
            otableActivity0.h();
            return;
        }
        OtableActivity.access$finishIfHomeNotFetched(otableActivity0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.u
    public void onLoginFailed() {
        this.a.getBinding().drawerLayout.closeDrawer(0x800005);
        OtableActivity.access$finishIfHomeNotFetched(this.a);
    }
}

