package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.post.y;

public final class m implements l {
    public final l b;

    public m(l l0) {
        super();
        this.b = l0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((y)object0));
        return L.INSTANCE;
    }

    public final void invoke(y y0) {
        A.checkNotNullParameter(y0, "it");
        a a0 = new a(y0);
        this.b.invoke(a0);
    }
}

