package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.v5.presentation.screen.composable.util.f;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class k implements e {
    public final OcafeTableExploreFragment a;

    public k(OcafeTableExploreFragment ocafeTableExploreFragment0) {
        super();
        this.a = ocafeTableExploreFragment0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "<unused var>");
        OcafeTableExploreFragment ocafeTableExploreFragment0 = this.a;
        switch(m.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
            case 1: {
                ocafeTableExploreFragment0.j();
                return;
            }
            case 2: {
                TiaraSectionKt.clickCode$default(ocafeTableExploreFragment0.w, Layer.search_btn_2, null, null, null, 14, null);
                ocafeTableExploreFragment0.getNavigator().navigate(new f(null, 1, null));
            }
        }
    }
}

