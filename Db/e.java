package db;

import Ib.M1;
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
        M1 m10 = M1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(m10, "inflate(...)");
        return new f(m10, null);
    }
}

