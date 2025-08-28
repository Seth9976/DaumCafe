package net.daum.android.cafe.v5.presentation.screen.otable.home;

import android.view.View;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.t;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.W0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.dao.base.b;
import net.daum.android.cafe.extension.O;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.util.setting.l;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;
import r.k1;

public final class d implements e {
    public final OtableHomeFragment a;

    public d(OtableHomeFragment otableHomeFragment0) {
        super();
        this.a = otableHomeFragment0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        boolean z = true;
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "v");
        int v = j.$EnumSwitchMapping$0[navigationButtonType0.ordinal()];
        OtableHomeFragment otableHomeFragment0 = this.a;
        if(v != 1) {
            switch(v) {
                case 2: {
                    T.checkPublicProfile$default(otableHomeFragment0.n(), null, new h(otableHomeFragment0, 1), 1, null);
                    CafeBaseFragment.clickCode$default(otableHomeFragment0, Layer.profile_slide_menu, null, null, null, 14, null);
                    return;
                }
                case 3: {
                    k1 k10 = new k1(otableHomeFragment0.requireContext(), view0);
                    int v1 = W0.menu_otable;
                    Pair pair0 = t.to(T0.group_menu_table_dev_server_only, Boolean.valueOf(b.INSTANCE.getTableServer().isDev()));
                    Integer integer0 = T0.group_menu_table_dev_cbt_server_only;
                    if(!b.INSTANCE.getTableServer().isDevOrCbt() || !l.isDev()) {
                        z = false;
                    }
                    O.inflateWithGroupCondition(k10, v1, new Pair[]{pair0, t.to(integer0, Boolean.valueOf(z))});
                    k10.setOnMenuItemClickListener(new f(otableHomeFragment0));
                    k10.show();
                    return;
                }
                case 4: {
                    T.checkPublicProfile$default(otableHomeFragment0.n(), null, new h(otableHomeFragment0, 3), 1, null);
                    CafeBaseFragment.clickCode$default(otableHomeFragment0, Layer.table_favorite_btn_2, null, null, null, 14, null);
                    return;
                }
                case 5: {
                    T.checkPublicProfile$default(otableHomeFragment0.n(), null, new h(otableHomeFragment0, 2), 1, null);
                    CafeBaseFragment.clickCode$default(otableHomeFragment0, Layer.table_noti_btn_2, null, null, null, 14, null);
                    return;
                }
                default: {
                    return;
                }
            }
        }
        otableHomeFragment0.j();
    }
}

