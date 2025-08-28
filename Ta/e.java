package ta;

import Ib.p3;
import Jd.a;
import android.view.View;
import android.widget.LinearLayout;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class e extends a {
    public static final int $stable;
    public static final c Companion;
    public d b;

    static {
        e.Companion = new c(null);
        e.$stable = 8;
    }

    public e(p3 p30, View view0, s s0) {
        LinearLayout linearLayout0 = p30.getRoot();
        A.checkNotNullExpressionValue(linearLayout0, "getRoot(...)");
        super(linearLayout0, view0);
        ta.a a0 = new ta.a(this, 0);
        p30.deleteFromMyFeedButton.setOnClickListener(a0);
        ta.a a1 = new ta.a(this, 1);
        p30.unsubscribeButton.setOnClickListener(a1);
    }

    public final e setOnClickListener(d d0) {
        A.checkNotNullParameter(d0, "onClickListener");
        this.b = d0;
        return this;
    }
}

