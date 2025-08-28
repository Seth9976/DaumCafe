package net.daum.android.cafe.activity.cafe.home.base;

import U7.l;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.r;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.base.i;
import p9.c;
import p9.e;
import p9.f;
import p9.g;
import p9.h;

public final class d implements l {
    public final int b;
    public final CafeHomeFragment c;

    public d(CafeHomeFragment cafeHomeFragment0, int v) {
        this.b = v;
        this.c = cafeHomeFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = null;
        CafeHomeFragment cafeHomeFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((h)object0), "action");
                if(((h)object0) instanceof p9.d) {
                    t.click$default(Section.cafe, Page.cafe_home_tab, Layer.quickmenu_btn, null, null, null, 56, null);
                    return L.INSTANCE;
                }
                if(((h)object0) instanceof f) {
                    t.click$default(Section.cafe, Page.cafe_home_tab, Layer.search_btn, null, null, null, 56, null);
                    O.onClickSearch$default(cafeHomeFragment0.m(), null, null, null, 7, null);
                    return L.INSTANCE;
                }
                if(((h)object0) instanceof c) {
                    cafeHomeFragment0.m().onClickJoin();
                    t.click$default(Section.cafe, Page.cafe_home_tab, Layer.join_btn_2, null, null, null, 56, null);
                    return L.INSTANCE;
                }
                if(((h)object0) instanceof g) {
                    O.onClickWrite$default(cafeHomeFragment0.m(), null, 1, null);
                    t.click$default(Section.cafe, Page.cafe_home_tab, Layer.write_btn, null, null, null, 56, null);
                    return L.INSTANCE;
                }
                if(!(((h)object0) instanceof e)) {
                    throw new NoWhenBranchMatchedException();
                }
                t.click$default(Section.cafe, Page.cafe_home_tab, Layer.refresh_btn, null, null, null, 56, null);
                cafeHomeFragment0.n().setEvent(CafeHomeEventType.Refresh);
                return L.INSTANCE;
            }
            case 1: {
                String s = ((r)object0).getGrpCode();
                String s1 = ((r)object0).getFldId();
                cafeHomeFragment0.getClass();
                if(!z.isEmpty(s) && !z.isEmpty(s1)) {
                    CafeDataModel cafeDataModel0 = (CafeDataModel)((CafeAsyncState)((i)cafeHomeFragment0.m().getCafeInfoFlow()).getValue()).invoke();
                    if(cafeDataModel0 != null) {
                        CafeInfo cafeInfo0 = cafeDataModel0.getCafeInfo();
                        if(cafeInfo0 != null) {
                            object1 = cafeInfo0.getGrpcode();
                        }
                    }
                    if(A.areEqual(object1, s)) {
                        cafeHomeFragment0.n().setEvent(CafeHomeEventType.Refresh);
                    }
                }
                return L.INSTANCE;
            }
            default: {
                Void void0 = (Void)object0;
                cafeHomeFragment0.n().setEvent(CafeHomeEventType.Refresh);
                return L.INSTANCE;
            }
        }
    }
}

