package Wc;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import bd.h;
import kotlin.L;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.domain.model.RecentShotQueryModel;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.Shots;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconType;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTextKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.m;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.E;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.u;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class q implements p {
    public final int b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public q(w w0, a a0, String s, U7.q q0, int v, int v1) {
        this.b = 7;
        super();
        this.f = w0;
        this.e = a0;
        this.h = s;
        this.g = q0;
        this.c = v;
        this.d = v1;
    }

    public q(w w0, O0 o00, p p0, p p1, int v, int v1) {
        this.b = 11;
        super();
        this.e = w0;
        this.g = o00;
        this.f = p0;
        this.h = p1;
        this.c = v;
        this.d = v1;
    }

    public q(w w0, O0 o00, i i0, U7.q q0, int v, int v1) {
        this.b = 10;
        super();
        this.e = w0;
        this.f = o00;
        this.h = i0;
        this.g = q0;
        this.c = v;
        this.d = v1;
    }

    public q(w w0, Object object0, a a0, a a1, int v, int v1, int v2) {
        this.b = v2;
        this.f = w0;
        this.g = object0;
        this.e = a0;
        this.h = a1;
        this.c = v;
        this.d = v1;
        super();
    }

    public q(Object object0, Object object1, Object object2, p p0, int v, int v1, int v2) {
        this.b = v2;
        this.e = object0;
        this.g = object1;
        this.h = object2;
        this.f = p0;
        this.c = v;
        this.d = v1;
        super();
    }

    public q(Object object0, Object object1, Object object2, Object object3, int v, int v1, int v2) {
        this.b = v2;
        this.e = object0;
        this.f = object1;
        this.g = object2;
        this.h = object3;
        this.c = v;
        this.d = v1;
        super();
    }

    public q(HomeQuickIconType homeQuickIconType0, PagerState pagerState0, int v, a a0, l l0, int v1) {
        this.b = 13;
        super();
        this.f = homeQuickIconType0;
        this.g = pagerState0;
        this.c = v;
        this.e = a0;
        this.h = l0;
        this.d = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                t.HomeTitle(((a)this.e), ((p)this.f), ((U7.q)this.g), ((U7.q)this.h), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).getClass();
                h.a(((w)this.e), ((String)this.f), ((String)this.g), ((String)this.h), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                hd.h.SearchShotQueryListItem(((w)this.e), ((String)this.f), ((String)this.g), ((l)this.h), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 3: {
                ((Integer)object1).intValue();
                hd.h.SearchShotQueryListItem(((w)this.e), ((RecentShotQueryModel)this.f), ((l)this.g), ((l)this.h), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 4: {
                ((Integer)object1).intValue();
                FlowKt.collectAsEventWithLifecycle(((kotlinx.coroutines.flow.h)this.e), ((F)this.g), ((Lifecycle.State)this.h), ((p)this.f), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 5: {
                ((Integer)object1).intValue();
                TiaraSectionKt.viewImpUserAction(((n)this.e), this.g, ((l)this.h), ((p)this.f), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 6: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.base.L.collectAsEventWithLifecycle(((CafeStateViewModel)this.e), ((F)this.g), ((Lifecycle.State)this.h), ((p)this.f), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 7: {
                ((Integer)object1).intValue();
                m.CafeBottomSheetColumn(((w)this.f), ((a)this.e), ((String)this.h), ((U7.q)this.g), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 8: {
                ((Integer)object1).intValue();
                o0.CafeNavigationBar(((w)this.e), ((NavigationBarTemplate)this.f), ((l)this.g), ((e)this.h), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 9: {
                ((Integer)object1).intValue();
                CafeTextKt.CafeResponsiveTextLayout(((w)this.e), ((String)this.g), ((k0)this.h), ((p)this.f), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 10: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.composable.ocafe.w.OcafeResultFilterItem(((w)this.e), ((O0)this.f), ((i)this.h), ((U7.q)this.g), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 11: {
                ((Integer)object1).intValue();
                E.OcafeTableNameListItem(((w)this.e), ((O0)this.g), ((p)this.f), ((p)this.h), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 12: {
                ((Integer)object1).intValue();
                u.SideMenuTableMyProfile(((w)this.f), ((OcafeProfile)this.g), ((a)this.e), ((a)this.h), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 13: {
                ((Integer)object1).intValue();
                b0.f(((HomeQuickIconType)this.f), ((PagerState)this.g), this.c, ((a)this.e), ((l)this.h), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 14: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.otable.post.w.OcafePostFavoriteGuidePopupScreen(((w)this.f), ((String)this.g), ((a)this.e), ((a)this.h), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.otable.shot.q.ShotItemFlowLayout(((w)this.e), ((Shots)this.f), ((l)this.g), ((String)this.h), ((o)object0), (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
        }
    }
}

