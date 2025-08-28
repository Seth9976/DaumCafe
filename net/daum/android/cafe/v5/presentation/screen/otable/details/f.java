package net.daum.android.cafe.v5.presentation.screen.otable.details;

import android.view.View;
import androidx.navigation.fragment.g;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class f implements e {
    public final int a;
    public final CafeNewBaseFragment b;

    public f(CafeNewBaseFragment cafeNewBaseFragment0, int v) {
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
            if(r.$EnumSwitchMapping$0[navigationButtonType0.ordinal()] == 1) {
                ((OtableSuspendProfileListFragment)cafeNewBaseFragment0).j();
            }
            return;
        }
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "<unused var>");
        switch(i.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
            case 1: {
                g.findNavController(((OtableDetailsFragment)cafeNewBaseFragment0)).popBackStack();
                return;
            }
            case 2: {
                T.checkPublicProfile$default(((OtableViewModel)((OtableDetailsFragment)cafeNewBaseFragment0).r.getValue()), null, new net.daum.android.cafe.v5.presentation.screen.otable.details.e(((OtableDetailsFragment)cafeNewBaseFragment0), 0), 1, null);
                CafeBaseFragment.clickCode$default(((OtableDetailsFragment)cafeNewBaseFragment0), Layer.table_favorite_btn, null, null, null, 14, null);
            }
        }
    }
}

