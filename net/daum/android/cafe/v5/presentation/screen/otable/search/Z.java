package net.daum.android.cafe.v5.presentation.screen.otable.search;

import android.view.View;
import androidx.navigation.fragment.g;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class z implements e {
    public final int a;
    public final CafeNewBaseFragment b;

    public z(CafeNewBaseFragment cafeNewBaseFragment0, int v) {
        this.a = v;
        this.b = cafeNewBaseFragment0;
        super();
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        CafeNewBaseFragment cafeNewBaseFragment0 = this.b;
        if(this.a != 0) {
            A.checkNotNullParameter(navigationButtonType0, "type");
            A.checkNotNullParameter(view0, "<unused var>");
            if(navigationButtonType0 == NavigationButtonType.BACK) {
                g.findNavController(((OtableSearchResultFragment)cafeNewBaseFragment0)).navigateUp();
            }
            return;
        }
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "<unused var>");
        if(B.$EnumSwitchMapping$0[navigationButtonType0.ordinal()] == 1) {
            ((OtableSearchFragment)cafeNewBaseFragment0).hideKeyboard();
            ((OtableSearchFragment)cafeNewBaseFragment0).j();
        }
    }
}

