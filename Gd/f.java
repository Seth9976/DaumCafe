package gd;

import Fa.F;
import Ib.S1;
import U7.a;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.ViewKt;

public final class f {
    public f(s s0) {
        super();
    }

    public final g create(ViewGroup viewGroup0, a a0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(a0, "onNewClick");
        S1 s10 = S1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(s10.btnProfileNew, "btnProfileNew");
        F f0 = new F(a0, 9);
        ViewKt.onClick$default(s10.btnProfileNew, 0L, 0, false, false, false, f0, 0x1F, null);
        A.checkNotNullExpressionValue(s10, "apply(...)");
        return new g(s10);
    }
}

