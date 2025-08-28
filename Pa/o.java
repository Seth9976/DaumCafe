package pa;

import Ib.A2;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class o {
    public o(s s0) {
        super();
    }

    public final u create(ViewGroup viewGroup0, p p0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(p0, "onClickListener");
        A2 a20 = A2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(a20, "inflate(...)");
        return new u(a20, p0);
    }
}

