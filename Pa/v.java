package pa;

import Ib.B2;
import U7.p;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class v {
    public v(s s0) {
        super();
    }

    public final x create(ViewGroup viewGroup0, p p0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(p0, "onSelectListener");
        B2 b20 = B2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(b20, "inflate(...)");
        return new x(b20, p0);
    }
}

