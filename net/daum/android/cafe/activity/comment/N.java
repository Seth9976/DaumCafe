package net.daum.android.cafe.activity.comment;

import android.view.View;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class n implements e {
    public final CommentsFragment a;

    public n(CommentsFragment commentsFragment0) {
        super();
        this.a = commentsFragment0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "<unused var>");
        CommentsFragment commentsFragment0 = this.a;
        switch(x.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
            case 1: {
                commentsFragment0.p();
                O o0 = commentsFragment0.getActivity();
                if(o0 != null) {
                    OnBackPressedDispatcher onBackPressedDispatcher0 = o0.getOnBackPressedDispatcher();
                    if(onBackPressedDispatcher0 != null) {
                        onBackPressedDispatcher0.onBackPressed();
                    }
                }
                return;
            }
            case 2: {
                CafeBaseFragment.clickCode$default(commentsFragment0, Layer.search_btn, null, null, null, 14, null);
                commentsFragment0.s(true);
            }
        }
    }
}

