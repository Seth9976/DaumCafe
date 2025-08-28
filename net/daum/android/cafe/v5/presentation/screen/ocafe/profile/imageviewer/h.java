package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import U7.a;
import U7.l;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.widget.cafelayout.ProgressableView;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class h implements e {
    public final a a;
    public final l b;
    public final OcafeImage c;

    public h(a a0, l l0, OcafeImage ocafeImage0) {
        super();
        this.a = a0;
        this.b = l0;
        this.c = ocafeImage0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "view");
        switch(j.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
            case 1: {
                this.a.invoke();
                return;
            }
            case 2: {
                ProgressableView progressableView0 = view0 instanceof ProgressableView ? ((ProgressableView)view0) : null;
                if(progressableView0 != null) {
                    progressableView0.showShortProgress();
                }
                String s = this.c.originOrEmpty();
                this.b.invoke(s);
            }
        }
    }
}

