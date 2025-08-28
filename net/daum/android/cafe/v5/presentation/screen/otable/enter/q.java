package net.daum.android.cafe.v5.presentation.screen.otable.enter;

import U7.a;
import U7.l;
import androidx.fragment.app.A0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;

public final class q {
    public q(s s0) {
        super();
    }

    public final r invoke(OtableActivity otableActivity0, OtableViewModel otableViewModel0, l l0, l l1, a a0) {
        A.checkNotNullParameter(otableActivity0, "activity");
        A.checkNotNullParameter(otableViewModel0, "viewModel");
        A.checkNotNullParameter(l0, "onStart");
        A.checkNotNullParameter(l1, "onError");
        A.checkNotNullParameter(a0, "onFinish");
        A0 a00 = otableActivity0.getSupportFragmentManager();
        A.checkNotNullExpressionValue(a00, "getSupportFragmentManager(...)");
        return new r(otableActivity0, a00, otableViewModel0, l0, l1, a0, null);
    }
}

