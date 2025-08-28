package net.daum.android.cafe.activity.cafe.articlelist.read;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

public final class l {
    public static final int $stable;
    public final U7.l a;

    public l(U7.l l0) {
        A.checkNotNullParameter(l0, "requestor");
        super();
        this.a = l0;
    }

    public final k load(View view0, ReadUnreadCheckable readUnreadCheckable0, U7.l l0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        A.checkNotNullParameter(l0, "onResult");
        k k0 = new k(this.a);
        k0.callback(l0);
        k0.content(readUnreadCheckable0);
        k0.into(view0);
        return k0;
    }
}

