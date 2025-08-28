package net.daum.android.cafe.activity.cafe.home;

import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import androidx.fragment.app.r0;
import kotlin.jvm.internal.A;
import v9.r;

public final class z extends r0 {
    public final FanCafeHomeDelegate a;

    public z(FanCafeHomeDelegate fanCafeHomeDelegate0) {
        this.a = fanCafeHomeDelegate0;
        super();
    }

    @Override  // androidx.fragment.app.r0
    public void onFragmentPaused(A0 a00, J j0) {
        A.checkNotNullParameter(a00, "fm");
        A.checkNotNullParameter(j0, "f");
        FanCafeHomeDelegate fanCafeHomeDelegate0 = this.a;
        if(A.areEqual(j0, fanCafeHomeDelegate0.a)) {
            r r0 = fanCafeHomeDelegate0.g;
            if(r0 == null) {
                A.throwUninitializedPropertyAccessException("customHeaderView");
                r0 = null;
            }
            r0.onPause();
        }
    }

    @Override  // androidx.fragment.app.r0
    public void onFragmentResumed(A0 a00, J j0) {
        A.checkNotNullParameter(a00, "fm");
        A.checkNotNullParameter(j0, "f");
        FanCafeHomeDelegate fanCafeHomeDelegate0 = this.a;
        if(A.areEqual(j0, fanCafeHomeDelegate0.a)) {
            r r0 = fanCafeHomeDelegate0.g;
            if(r0 == null) {
                A.throwUninitializedPropertyAccessException("customHeaderView");
                r0 = null;
            }
            r0.onResume();
        }
    }
}

