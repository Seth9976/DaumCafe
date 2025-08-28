package net.daum.android.cafe.activity.profile.view;

import android.view.View;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class j implements e {
    public final k a;

    public j(k k0) {
        super();
        this.a = k0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        if(navigationButtonType0 == NavigationButtonType.BACK) {
            this.a.a.finish();
        }
    }
}

