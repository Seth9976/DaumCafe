package net.daum.android.cafe.v5.presentation.screen.home.create;

import U7.a;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class j implements e {
    public final a a;

    public j(a a0) {
        super();
        this.a = a0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "view");
        if(k.$EnumSwitchMapping$0[navigationButtonType0.ordinal()] == 1) {
            this.a.invoke();
        }
    }
}

