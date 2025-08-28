package yd;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.g;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;
import net.daum.android.cafe.widget.cafelayout.tabbar.sub.c;

public final class a implements g, c {
    public final CafeLayout b;

    public a(CafeLayout cafeLayout0) {
        this.b = cafeLayout0;
        super();
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.tabbar.sub.c
    public void onClickButton(TabBarButton.Type tabBarButton$Type0, View view0) {
        A.checkNotNullParameter(tabBarButton$Type0, "type");
        A.checkNotNullParameter(view0, "v");
        c c0 = this.b.O;
        if(c0 != null) {
            c0.onClickButton(tabBarButton$Type0, view0);
        }
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.g
    public void onClickTitle(View view0) {
        A.checkNotNullParameter(view0, "v");
        g g0 = this.b.L;
        if(g0 != null) {
            g0.onClickTitle(view0);
        }
    }
}

