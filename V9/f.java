package v9;

import Ib.n1;
import android.view.LayoutInflater;
import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public final g create(ViewGroup viewGroup0, View.OnTouchListener view$OnTouchListener0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(view$OnTouchListener0, "onTouchListener");
        n1 n10 = n1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        n10.getRoot().setOnTouchListener(view$OnTouchListener0);
        A.checkNotNullExpressionValue(n10, "apply(...)");
        return new g(n10);
    }
}

