package za;

import android.view.View;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class b implements e {
    public final d a;

    public b(d d0) {
        super();
        this.a = d0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        d d0 = this.a;
        switch(c.a[navigationButtonType0.ordinal()]) {
            case 1: {
                d0.b.finishWithCancel();
                return;
            }
            case 2: {
                d0.b.submit(d0.f.getAllItems());
            }
        }
    }
}

