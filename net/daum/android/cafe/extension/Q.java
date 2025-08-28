package net.daum.android.cafe.extension;

import U0.g;
import android.view.View;
import java.util.function.Consumer;
import kotlin.jvm.internal.A;

public final class q extends g {
    public final Consumer a;

    public q(Consumer consumer0) {
        this.a = consumer0;
        super();
    }

    @Override  // U0.g
    public void onDrawerClosed(View view0) {
        A.checkNotNullParameter(view0, "drawerView");
        this.a.accept(Boolean.FALSE);
    }

    @Override  // U0.g
    public void onDrawerOpened(View view0) {
        A.checkNotNullParameter(view0, "drawerView");
        this.a.accept(Boolean.TRUE);
    }
}

