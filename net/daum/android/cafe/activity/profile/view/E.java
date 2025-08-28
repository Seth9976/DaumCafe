package net.daum.android.cafe.activity.profile.view;

import android.view.View;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public final class e implements net.daum.android.cafe.widget.cafelayout.navigationbar.e {
    public final h a;

    public e(h h0) {
        super();
        this.a = h0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        h h0 = this.a;
        switch(g.a[navigationButtonType0.ordinal()]) {
            case 1: {
                h0.a.finish();
                return;
            }
            case 2: {
                String s = h0.d.trim();
                String s1 = h0.c.getEditableText().toString().trim();
                h0.a.resetProfile(s, s1);
            }
        }
    }
}

