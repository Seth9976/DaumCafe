package v9;

import Ib.o1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.k;

public final class h {
    public h(s s0) {
        super();
    }

    public final j create(ViewGroup viewGroup0, View.OnTouchListener view$OnTouchListener0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(view$OnTouchListener0, "onTouchListener");
        Context context0 = viewGroup0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        o1 o10 = o1.inflate(LayoutInflater.from(k.scanForActivity(context0)), viewGroup0, false);
        o10.getRoot().setOnTouchListener(view$OnTouchListener0);
        A.checkNotNullExpressionValue(o10, "apply(...)");
        return new j(o10);
    }
}

