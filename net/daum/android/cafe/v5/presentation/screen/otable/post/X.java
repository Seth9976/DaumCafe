package net.daum.android.cafe.v5.presentation.screen.otable.post;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class x implements e {
    public final OtablePostFragment a;

    public x(OtablePostFragment otablePostFragment0) {
        super();
        this.a = otablePostFragment0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "<unused var>");
        if(F.$EnumSwitchMapping$0[navigationButtonType0.ordinal()] == 1) {
            this.a.j();
        }
    }
}

