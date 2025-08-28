package e9;

import android.view.View;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class c implements e {
    public final g a;

    public c(g g0) {
        super();
        this.a = g0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        if(navigationButtonType0 == NavigationButtonType.BACK) {
            this.a.b.getOnBackPressedDispatcher().onBackPressed();
        }
    }
}

