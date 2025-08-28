package net.daum.android.cafe.v5.presentation.screen.home.create;

import net.daum.android.cafe.v5.presentation.screen.ocafe.u;

public final class c implements u {
    public final CreateGuideFragment a;

    public c(CreateGuideFragment createGuideFragment0) {
        super();
        this.a = createGuideFragment0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.u
    public void onCancelCreateProfile() {
        u.super.onCancelCreateProfile();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.u
    public void onCreatedPublicProfile(boolean z) {
        this.a.createTable();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.u
    public void onLoginFailed() {
        u.super.onLoginFailed();
    }
}

