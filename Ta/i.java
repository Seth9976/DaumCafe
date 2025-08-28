package ta;

import Ib.q3;
import Jd.a;
import android.view.View;
import android.widget.LinearLayout;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class i extends a {
    public static final int $stable;
    public static final g Companion;
    public h b;

    static {
        i.Companion = new g(null);
        i.$stable = 8;
    }

    public i(q3 q30, View view0, s s0) {
        LinearLayout linearLayout0 = q30.getRoot();
        A.checkNotNullExpressionValue(linearLayout0, "getRoot(...)");
        super(linearLayout0, view0);
        f f0 = new f(this, 0);
        q30.deleteFromMyFeedButton.setOnClickListener(f0);
        f f1 = new f(this, 1);
        q30.unsubscribeFromBoardButton.setOnClickListener(f1);
        f f2 = new f(this, 2);
        q30.unsubscribeFromAllBoardButton.setOnClickListener(f2);
    }

    public final i setOnClickListener(h h0) {
        A.checkNotNullParameter(h0, "onClickListener");
        this.b = h0;
        return this;
    }
}

