package net.daum.android.cafe.extension;

import U0.g;
import U7.l;
import android.view.View;
import kotlin.jvm.internal.A;

public final class p extends g {
    public final l a;

    public p(l l0) {
        this.a = l0;
        super();
    }

    @Override  // U0.g
    public void onDrawerOpened(View view0) {
        A.checkNotNullParameter(view0, "drawerView");
        this.a.invoke(view0);
    }
}

