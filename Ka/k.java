package Ka;

import Ib.g2;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k {
    public k(s s0) {
        super();
    }

    public final l create(ViewGroup viewGroup0, U7.l l0, U7.l l1) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(l0, "onClick");
        A.checkNotNullParameter(l1, "onDeleteClicked");
        g2 g20 = g2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(g20, "inflate(...)");
        return new l(g20, l0, l1, null);
    }
}

