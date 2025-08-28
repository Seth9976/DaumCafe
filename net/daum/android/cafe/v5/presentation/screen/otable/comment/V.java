package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import A7.q;
import kotlin.jvm.internal.A;

public final class v implements q {
    public final n b;

    public v(n n0) {
        super();
        this.b = n0;
    }

    @Override  // A7.q
    public final boolean test(Object object0) {
        A.checkNotNullParameter(object0, "p0");
        return ((Boolean)this.b.invoke(object0)).booleanValue();
    }
}

