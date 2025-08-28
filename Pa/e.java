package pa;

import Ib.F2;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class e {
    public e(s s0) {
        super();
    }

    public final f create(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        F2 f20 = F2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(f20, "inflate(...)");
        return new f(f20, null);
    }
}

