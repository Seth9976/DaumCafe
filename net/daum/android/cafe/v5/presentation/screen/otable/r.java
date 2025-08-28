package net.daum.android.cafe.v5.presentation.screen.otable;

import U0.g;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.T;

public final class r extends g {
    public final OtableActivity a;

    public r(OtableActivity otableActivity0) {
        this.a = otableActivity0;
        super();
    }

    @Override  // U0.g
    public void onDrawerClosed(View view0) {
        A.checkNotNullParameter(view0, "drawerView");
        this.a.z.setEnabled(false);
        OtableActivity.access$getDrawerViewModel(this.a).onDrawerStateChanged(false);
    }

    @Override  // U0.g
    public void onDrawerOpened(View view0) {
        A.checkNotNullParameter(view0, "drawerView");
        this.a.z.setEnabled(true);
        OtableActivity.access$getDrawerViewModel(this.a).onDrawerStateChanged(true);
        T.checkPublicProfile$default(this.a.i(), null, new n(this.a, 3), 1, null);
    }
}

