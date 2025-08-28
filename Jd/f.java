package Jd;

import Ib.l3;
import android.view.LayoutInflater;
import android.view.View;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public final h create(View view0, int v, g g0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(g0, "listener");
        l3 l30 = l3.inflate(LayoutInflater.from(view0.getContext()));
        A.checkNotNullExpressionValue(l30, "inflate(...)");
        return new h(l30, view0, v, g0, null);
    }
}

