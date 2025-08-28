package A9;

import Ib.F1;
import U7.l;
import U7.q;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final e create(ViewGroup viewGroup0, l l0, q q0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(l0, "onMenuBoardClick");
        A.checkNotNullParameter(q0, "onFavoriteStateChange");
        F1 f10 = F1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(f10, "inflate(...)");
        return new e(f10, l0, q0, null);
    }
}

