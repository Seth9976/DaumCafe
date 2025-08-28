package ed;

import Ib.Q1;
import U7.l;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final c create(ViewGroup viewGroup0, l l0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(l0, "onClick");
        Q1 q10 = Q1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(q10, "inflate(...)");
        return new c(q10, l0);
    }
}

