package net.daum.android.cafe.v5.presentation.base;

import U7.a;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;

public final class p implements a {
    public final int b;
    public final CafeNewBaseFragment c;

    public p(CafeNewBaseFragment cafeNewBaseFragment0, int v) {
        this.b = v;
        this.c = cafeNewBaseFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            Object object0 = this.c.getViewLifecycleOwner();
            A.checkNotNullExpressionValue(object0, "getViewLifecycleOwner(...)");
            return object0;
        }
        O o0 = this.c.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        return new CommonViewModelEventCollector(o0, new p(this.c, 1));
    }
}

