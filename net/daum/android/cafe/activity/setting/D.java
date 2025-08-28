package net.daum.android.cafe.activity.setting;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class d implements e {
    public final int a;
    public final CafeBaseFragment b;

    public d(CafeBaseFragment cafeBaseFragment0, int v) {
        this.a = v;
        this.b = cafeBaseFragment0;
        super();
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        CafeBaseFragment cafeBaseFragment0 = this.b;
        switch(this.a) {
            case 0: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((f)cafeBaseFragment0).j();
                }
                return;
            }
            case 1: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((i)cafeBaseFragment0).j();
                }
                return;
            }
            case 2: {
                ((p)cafeBaseFragment0).getClass();
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((p)cafeBaseFragment0).j();
                }
                return;
            }
            case 3: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((z)cafeBaseFragment0).j();
                }
                return;
            }
            case 4: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((H)cafeBaseFragment0).j();
                }
                return;
            }
            case 5: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((ManageUserDataFragment)cafeBaseFragment0).j();
                }
                return;
            }
            case 6: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((L)cafeBaseFragment0).j();
                }
                return;
            }
            case 7: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((U)cafeBaseFragment0).j();
                }
                return;
            }
            case 8: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((Z)cafeBaseFragment0).j();
                }
                return;
            }
            case 9: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((t0)cafeBaseFragment0).j();
                }
                return;
            }
            case 10: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((w0)cafeBaseFragment0).j();
                }
                return;
            }
            case 11: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((SettingFragment)cafeBaseFragment0).j();
                }
                return;
            }
            default: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((T0)cafeBaseFragment0).j();
                }
            }
        }
    }
}

