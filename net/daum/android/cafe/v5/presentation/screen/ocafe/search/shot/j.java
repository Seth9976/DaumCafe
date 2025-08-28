package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class j implements e {
    public final OcafeSearchShotFragment a;

    public j(OcafeSearchShotFragment ocafeSearchShotFragment0) {
        super();
        this.a = ocafeSearchShotFragment0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "<unused var>");
        if(navigationButtonType0 == NavigationButtonType.BACK) {
            this.a.j();
        }
    }
}

