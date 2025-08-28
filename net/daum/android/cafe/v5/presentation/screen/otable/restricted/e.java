package net.daum.android.cafe.v5.presentation.screen.otable.restricted;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.presentation.screen.composable.common.b;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.l;
import net.daum.android.cafe.v5.presentation.screen.otable.write.setting.OtableWriteSettingActivity;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import ob.m;
import za.h;
import za.i;

public final class e implements net.daum.android.cafe.widget.cafelayout.navigationbar.e {
    public final int a;
    public final Object b;

    public e(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        Object object0 = this.b;
        switch(this.a) {
            case 0: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                switch(g.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
                    case 1: {
                        ((OtableRestrictedHomeFragment)object0).j();
                        return;
                    }
                    case 2: {
                        T.checkPublicProfile$default(((OtableViewModel)((OtableRestrictedHomeFragment)object0).r.getValue()), null, new b(((OtableRestrictedHomeFragment)object0), 4), 1, null);
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
            case 1: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                switch(l.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
                    case 1: {
                        ((OtableAddShotFragment)object0).j();
                        return;
                    }
                    case 2: {
                        ((OtableAddShotFragment)object0).p().setShotList();
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
            case 2: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((OtableWriteSettingActivity)object0).getOnBackPressedDispatcher().onBackPressed();
                }
                return;
            }
            case 3: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((m)object0).b.getOnBackPressedDispatcher().onBackPressed();
                }
                return;
            }
            case 4: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "v");
                net.daum.android.cafe.widget.cafelayout.navigationbar.e e0 = ((CafeLayout)object0).K;
                if(e0 != null) {
                    e0.onClickButton(navigationButtonType0, view0);
                }
                return;
            }
            default: {
                ((i)object0).getClass();
                switch(h.a[navigationButtonType0.ordinal()]) {
                    case 1: {
                        ((i)object0).b.doCancel();
                        return;
                    }
                    case 2: {
                        ((i)object0).b.doSave(((i)object0).c.getAllItems());
                    }
                }
            }
        }
    }
}

