package e9;

import android.view.View;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class j implements e {
    public final l a;

    public j(l l0) {
        super();
        this.a = l0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        l l0 = this.a;
        switch(k.a[navigationButtonType0.ordinal()]) {
            case 1: {
                l0.b.getOnBackPressedDispatcher().onBackPressed();
                return;
            }
            case 2: {
                l0.x.load();
            }
        }
    }
}

