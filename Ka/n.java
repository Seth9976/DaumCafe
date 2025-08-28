package Ka;

import Ib.h2;
import U7.l;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class n {
    public n(s s0) {
        super();
    }

    public final o create(ViewGroup viewGroup0, l l0, l l1) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(l0, "onClick");
        A.checkNotNullParameter(l1, "onFavoriteStateChanged");
        h2 h20 = h2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(h20, "inflate(...)");
        return new o(h20, l0, l1, null);
    }
}

