package o9;

import Ib.k1;
import U7.l;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a {
    public a(s s0) {
        super();
    }

    public final b create(ViewGroup viewGroup0, l l0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(l0, "onClickUnblock");
        k1 k10 = k1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(k10, "inflate(...)");
        return new b(k10, l0, null);
    }
}

