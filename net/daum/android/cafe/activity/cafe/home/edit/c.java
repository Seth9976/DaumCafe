package net.daum.android.cafe.activity.cafe.home.edit;

import android.content.Context;
import android.view.View;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class c implements e {
    public final EditCafeHomeFragment a;
    public final CafeLayout b;

    public c(EditCafeHomeFragment editCafeHomeFragment0, CafeLayout cafeLayout0) {
        super();
        this.a = editCafeHomeFragment0;
        this.b = cafeLayout0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "<unused var>");
        EditCafeHomeFragment editCafeHomeFragment0 = this.a;
        switch(net.daum.android.cafe.activity.cafe.home.edit.e.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
            case 1: {
                O o0 = editCafeHomeFragment0.getActivity();
                if(o0 != null) {
                    OnBackPressedDispatcher onBackPressedDispatcher0 = o0.getOnBackPressedDispatcher();
                    if(onBackPressedDispatcher0 != null) {
                        onBackPressedDispatcher0.onBackPressed();
                    }
                }
                return;
            }
            case 2: {
                EditCafeHomeViewModel editCafeHomeViewModel0 = editCafeHomeFragment0.l();
                Context context0 = this.b.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                editCafeHomeViewModel0.confirmEditHome(context0);
            }
        }
    }
}

