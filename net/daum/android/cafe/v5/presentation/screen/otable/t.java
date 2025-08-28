package net.daum.android.cafe.v5.presentation.screen.otable;

import androidx.activity.G;

public final class t extends G {
    public final OtableActivity a;

    public t(OtableActivity otableActivity0) {
        this.a = otableActivity0;
        super(false);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        this.a.closeDrawer(0x800005);
    }
}

