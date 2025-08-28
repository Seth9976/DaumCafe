package pa;

import Ib.C2;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class g {
    public g(s s0) {
        super();
    }

    public final h create(ViewGroup viewGroup0, c c0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(c0, "onClickListener");
        C2 c20 = C2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(c20, "inflate(...)");
        return new h(c20, c0, null);
    }
}

