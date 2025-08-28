package db;

import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import vd.b;

public final class l {
    public l(s s0) {
        super();
    }

    public final b create(Context context0, String[] arr_s, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(arr_s, "items");
        b b0 = new m();
        b0.initialize(context0, o.getBuilder());
        ((m)b0).setItem(arr_s);
        ((m)b0).setSelectedPosition(v);
        return b0;
    }
}

