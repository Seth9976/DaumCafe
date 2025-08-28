package db;

import Ib.L1;
import U7.p;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class g {
    public g(s s0) {
        super();
    }

    public final h create(ViewGroup viewGroup0, p p0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(p0, "onClick");
        L1 l10 = L1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(l10, "inflate(...)");
        return new h(l10, p0, null);
    }
}

