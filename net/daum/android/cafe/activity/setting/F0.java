package net.daum.android.cafe.activity.setting;

import android.view.View;
import androidx.fragment.app.A0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class f0 implements e {
    public final h0 a;

    public f0(h0 h00) {
        super();
        this.a = h00;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "v");
        if(navigationButtonType0 == NavigationButtonType.BACK) {
            A0 a00 = this.a.getFragmentManager();
            if(a00 == null) {
                return;
            }
            a00.popBackStackImmediate();
        }
    }
}

