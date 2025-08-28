package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import U7.s;
import Vc.u0;
import Wc.k;
import ad.c;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import dd.a;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HomeHotPlace;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Recommend;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.x;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.y;

public final class p implements s {
    public final int b;

    public p(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.s
    public final Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
        String s1;
        switch(this.b) {
            case 0: {
                boolean z1 = ((Boolean)object2).booleanValue();
                int v2 = (int)(((Integer)object4));
                A.checkNotNullParameter(((C)object0), "$this$CafeHorizontalPagerWithScrollableTabs");
                A.checkNotNullParameter(((String)object1), "item");
                int v3 = (v2 & 0x30) == 0 ? (((androidx.compose.runtime.s)(((o)object3))).changed(((String)object1)) ? 0x20 : 16) | v2 : v2;
                if((v2 & 0x180) == 0) {
                    v3 |= (((androidx.compose.runtime.s)(((o)object3))).changed(z1) ? 0x100 : 0x80);
                }
                if((v3 & 0x491) == 0x490 && ((androidx.compose.runtime.s)(((o)object3))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object3))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w0.CafeSelectableChip-xBv1rpU(PaddingKt.padding-VpY3zN4$default(w.Companion, 10.0f, 0.0f, 2, null), false, 0L, 0L, 0L, 0L, null, b.rememberComposableLambda(0x7DC2051B, true, new a(((String)object1), z1), ((o)object3), 54), ((o)object3), 0xC00006, 0x7E);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((C)object0), "$this$CafeHorizontalPagerWithScrollableTabs");
                A.checkNotNullParameter(((HomeHotPlace)object1), "item");
                k.HomeHorizontalPagerTab(PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 0.0f, 8.0f, 16.0f, 3, null), ((Boolean)object2).booleanValue(), b.rememberComposableLambda(0x7344F195, true, new u0(((HomeHotPlace)object1), 9), ((o)object3), 54), ((o)object3), ((int)(((Integer)object4))) >> 3 & 0x70 | 390, 0);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((C)object0), "$this$CafeHorizontalPagerWithScrollableTabs");
                A.checkNotNullParameter(((Recommend)object1), "tabItem");
                k.HomeHorizontalPagerTab(PaddingKt.padding-VpY3zN4$default(w.Companion, 4.0f, 0.0f, 2, null), ((Boolean)object2).booleanValue(), b.rememberComposableLambda(-287586074, true, new u0(((Recommend)object1), 10), ((o)object3), 54), ((o)object3), ((int)(((Integer)object4))) >> 3 & 0x70 | 390, 0);
                return L.INSTANCE;
            }
            default: {
                boolean z = ((Boolean)object2).booleanValue();
                int v = (int)(((Integer)object4));
                A.checkNotNullParameter(((C)object0), "$this$CafeHorizontalPagerWithScrollableTabs");
                A.checkNotNullParameter(((y)object1), "item");
                int v1 = (v & 0x30) == 0 ? (((androidx.compose.runtime.s)(((o)object3))).changed(((y)object1)) ? 0x20 : 16) | v : v;
                if((v & 0x180) == 0) {
                    v1 |= (((androidx.compose.runtime.s)(((o)object3))).changed(z) ? 0x100 : 0x80);
                }
                if((v1 & 0x491) == 0x490 && ((androidx.compose.runtime.s)(((o)object3))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object3))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w0 = PaddingKt.padding-VpY3zN4(w.Companion, 3.0f, 12.0f);
                boolean z2 = false;
                if(A.areEqual(((y)object1), x.INSTANCE)) {
                    z2 = true;
                    ((androidx.compose.runtime.s)(((o)object3))).startReplaceGroup(-1092047420);
                    String s = Z.k.stringResource(Z0.OcafeExploreTableActivity_ranking_tab, ((androidx.compose.runtime.s)(((o)object3))), 0);
                    ((androidx.compose.runtime.s)(((o)object3))).endReplaceGroup();
                    s1 = s;
                }
                else if(((y)object1) instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.explore.w) {
                    z2 = true;
                    ((androidx.compose.runtime.s)(((o)object3))).startReplaceGroup(-1092042363);
                    ((androidx.compose.runtime.s)(((o)object3))).endReplaceGroup();
                    s1 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.w)(((y)object1))).getCategory().getName();
                }
                if(z2) {
                    c.TableExploreTab(w0, s1, ((y)object1).getTableBadgeType(), z, ((o)object3), v1 << 3 & 0x1C00, 0);
                    return L.INSTANCE;
                }
                ((androidx.compose.runtime.s)(((o)object3))).startReplaceGroup(-1092050021);
                ((androidx.compose.runtime.s)(((o)object3))).endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

