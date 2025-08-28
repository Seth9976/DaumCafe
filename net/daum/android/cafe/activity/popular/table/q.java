package net.daum.android.cafe.activity.popular.table;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class q implements e {
    public final PopularTableListLayerFragment a;

    public q(PopularTableListLayerFragment popularTableListLayerFragment0) {
        super();
        this.a = popularTableListLayerFragment0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "<unused var>");
        if(navigationButtonType0 == NavigationButtonType.BACK) {
            this.a.j();
        }
    }
}

