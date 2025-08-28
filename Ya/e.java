package ya;

import android.view.View;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public final class e implements net.daum.android.cafe.widget.cafelayout.navigationbar.e {
    public final k a;

    public e(k k0) {
        super();
        this.a = k0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        k k0 = this.a;
        switch(i.a[navigationButtonType0.ordinal()]) {
            case 1: {
                ((c)k0.h).closeTagEditFragment();
                return;
            }
            case 2: {
                ((c)k0.h).requestSetTag();
            }
        }
    }
}

