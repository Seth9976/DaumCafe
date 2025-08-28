package net.daum.android.cafe.v5.presentation.screen.ocafe;

import androidx.activity.G;
import net.daum.android.cafe.activity.homemain.a;

public final class j extends G {
    public final OcafeMainFragment a;

    public j(OcafeMainFragment ocafeMainFragment0) {
        this.a = ocafeMainFragment0;
        super(false);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        this.a.p().event(a.INSTANCE);
    }
}

