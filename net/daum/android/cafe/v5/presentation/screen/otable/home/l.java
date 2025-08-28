package net.daum.android.cafe.v5.presentation.screen.otable.home;

import U7.a;
import android.content.Context;
import androidx.navigation.fragment.g;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.util.linkable.b;
import net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyFragment;

public final class l implements a {
    public final int b;
    public final OtableHomeFragment c;

    public l(OtableHomeFragment otableHomeFragment0, int v) {
        this.b = v;
        this.c = otableHomeFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        OtableHomeFragment otableHomeFragment0 = this.c;
        switch(this.b) {
            case 0: {
                return OtableHomeFragment.observeViewModel.1.invokeSuspend$lambda$0(otableHomeFragment0);
            }
            case 1: {
                K.navigateSafely$default(g.findNavController(otableHomeFragment0), T0.action_otableHomeFragment_to_otableModifyFragment, OtableModifyFragment.Companion.bundle(), null, 4, null);
                return L.INSTANCE;
            }
            default: {
                Context context0 = otableHomeFragment0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                return b.Companion.getInstance(context0);
            }
        }
    }
}

