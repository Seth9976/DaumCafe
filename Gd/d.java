package gd;

import Ib.R1;
import U7.l;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final e create(ViewGroup viewGroup0, l l0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(l0, "onClick");
        R1 r10 = R1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(r10, "inflate(...)");
        return new e(r10, l0);
    }
}

