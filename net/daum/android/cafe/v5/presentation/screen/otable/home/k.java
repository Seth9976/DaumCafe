package net.daum.android.cafe.v5.presentation.screen.otable.home;

import kotlin.jvm.internal.A;
import u5.f;
import u5.j;

public final class k implements f {
    public final OtableHomeFragment a;

    public k(OtableHomeFragment otableHomeFragment0) {
        super();
        this.a = otableHomeFragment0;
    }

    @Override  // u5.f
    public void onTabReselected(j j0) {
        A.checkNotNullParameter(j0, "tab");
        this.a.p().otableHomeTabReselected();
    }

    @Override  // u5.f
    public void onTabSelected(j j0) {
        A.checkNotNullParameter(j0, "tab");
    }

    @Override  // u5.f
    public void onTabUnselected(j j0) {
        A.checkNotNullParameter(j0, "tab");
    }
}

