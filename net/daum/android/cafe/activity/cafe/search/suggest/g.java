package net.daum.android.cafe.activity.cafe.search.suggest;

import U7.a;
import android.content.Context;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.search.SearchContentsFragment;

public final class g implements a {
    public final int b;
    public final i c;

    public g(i i0, int v) {
        this.b = v;
        this.c = i0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            b b0 = this.c.c;
            if(b0 == null) {
                A.throwUninitializedPropertyAccessException("presenter");
                b0 = null;
            }
            ((f)b0).removeAllHistory();
            return L.INSTANCE;
        }
        Context context0 = this.c.a.getRoot().getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        g g0 = new g(this.c, 1);
        SearchContentsFragment.Companion.showAlertResetHistory(context0, g0);
        return L.INSTANCE;
    }
}

