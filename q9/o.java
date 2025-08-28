package Q9;

import Ib.u1;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class o {
    public o(s s0) {
        super();
    }

    public final p create(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        u1 u10 = u1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(u10, "inflate(...)");
        return new p(u10);
    }
}

