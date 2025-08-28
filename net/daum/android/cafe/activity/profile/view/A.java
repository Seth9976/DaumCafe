package net.daum.android.cafe.activity.profile.view;

import android.view.View;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class a implements e {
    public final d a;

    public a(d d0) {
        super();
        this.a = d0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        d d0 = this.a;
        switch(c.a[navigationButtonType0.ordinal()]) {
            case 1: {
                d0.a.finish();
                return;
            }
            case 2: {
                String s = d0.d.getEditableText().toString();
                d0.a.updateName(s);
            }
        }
    }
}

