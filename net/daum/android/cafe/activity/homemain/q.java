package net.daum.android.cafe.activity.homemain;

import net.daum.android.cafe.v5.presentation.screen.ocafe.u;

public final class q implements u {
    public final HomeMainActivity a;

    public q(HomeMainActivity homeMainActivity0) {
        super();
        this.a = homeMainActivity0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.u
    public void onCancelCreateProfile() {
        this.a.getDrawerLayout().closeDrawer(0x800005);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.u
    public void onCreatedPublicProfile(boolean z) {
        HomeMainActivity.access$getOcafeViewModel(this.a).reloadPublicProfile();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.u
    public void onLoginFailed() {
        this.a.getDrawerLayout().closeDrawer(0x800005);
    }
}

