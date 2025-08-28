package A9;

import Ib.G1;
import U7.p;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public final h create(ViewGroup viewGroup0, p p0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(p0, "onMenuFolderClick");
        G1 g10 = G1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(g10, "inflate(...)");
        return new h(g10, p0, null);
    }
}

