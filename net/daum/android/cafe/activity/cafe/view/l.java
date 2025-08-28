package net.daum.android.cafe.activity.cafe.view;

import android.view.View;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class l implements e {
    public final m a;

    public l(m m0) {
        super();
        this.a = m0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        if(navigationButtonType0 == NavigationButtonType.BACK) {
            this.a.a.finish();
        }
    }
}

