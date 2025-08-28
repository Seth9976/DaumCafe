package net.daum.android.cafe.activity.cafe.view;

import U0.g;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class c extends g {
    public final CafeViewController a;

    public c(CafeViewController cafeViewController0) {
        this.a = cafeViewController0;
        super();
    }

    @Override  // U0.g
    public void onDrawerClosed(View view0) {
        A.checkNotNullParameter(view0, "drawerView");
        this.a.b.drawerLayout.setDrawerLockMode(1);
    }

    @Override  // U0.g
    public void onDrawerOpened(View view0) {
        A.checkNotNullParameter(view0, "drawerView");
        CafeViewController cafeViewController0 = this.a;
        cafeViewController0.b.menuLayout.replayProfileGif();
        if(j.isAccessibilityEnabled(cafeViewController0.a)) {
            a a0 = new a(cafeViewController0, 2);
            cafeViewController0.b.menuLayout.postDelayed(a0, 500L);
        }
        t.pageView(Section.cafe, Page.slide_menu);
    }
}

