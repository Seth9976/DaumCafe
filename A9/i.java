package A9;

import Ib.H1;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class i {
    public i(s s0) {
        super();
    }

    public final j create(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        H1 h10 = H1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(h10, "inflate(...)");
        return new j(h10, null);
    }
}

