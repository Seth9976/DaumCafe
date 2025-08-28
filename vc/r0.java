package Vc;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.o;
import androidx.compose.ui.g;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.v5.domain.model.OtableRankingInfoModel;
import net.daum.android.cafe.v5.presentation.model.OtableExploreItem;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconType;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.i;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.k;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTooltipPopupKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.c1;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;
import net.daum.android.cafe.v5.presentation.screen.otable.search.G;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.A;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.n;
import net.daum.android.cafe.v5.presentation.screen.otable.search.j;
import net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.y;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class r0 implements p {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final int f;
    public final int g;
    public final Object h;
    public final Object i;

    public r0(w w0, a a0, p p0, p p1, p p2, int v, int v1) {
        this.b = 5;
        super();
        this.c = w0;
        this.h = a0;
        this.d = p0;
        this.e = p1;
        this.i = p2;
        this.f = v;
        this.g = v1;
    }

    public r0(w w0, p p0, q q0, androidx.compose.runtime.internal.a a0, p p1, int v, int v1) {
        this.b = 0;
        super();
        this.c = w0;
        this.d = p0;
        this.h = q0;
        this.i = a0;
        this.e = p1;
        this.f = v;
        this.g = v1;
    }

    public r0(w w0, Object object0, Object object1, h h0, h h1, int v, int v1, int v2) {
        this.b = v2;
        this.c = w0;
        this.d = object0;
        this.e = object1;
        this.h = h0;
        this.i = h1;
        this.f = v;
        this.g = v1;
        super();
    }

    public r0(w w0, String s, WriteSelectTableItem writeSelectTableItem0, LazyListState lazyListState0, p p0, int v, int v1) {
        this.b = 11;
        super();
        this.c = w0;
        this.e = s;
        this.h = writeSelectTableItem0;
        this.i = lazyListState0;
        this.d = p0;
        this.f = v;
        this.g = v1;
    }

    public r0(w w0, b b0, PopularCard popularCard0, int v, l l0, List list0, int v1) {
        this.b = 3;
        super();
        this.c = w0;
        this.d = b0;
        this.e = popularCard0;
        this.f = v;
        this.h = l0;
        this.i = list0;
        this.g = v1;
    }

    public r0(w w0, OtableRankingInfoModel otableRankingInfoModel0, OtableExploreItem otableExploreItem0, p p0, p p1, int v, int v1) {
        this.b = 1;
        super();
        this.c = w0;
        this.h = otableRankingInfoModel0;
        this.i = otableExploreItem0;
        this.d = p0;
        this.e = p1;
        this.f = v;
        this.g = v1;
    }

    public r0(w w0, NavigationBarTemplate navigationBarTemplate0, e e0, p p0, q q0, int v, int v1) {
        this.b = 6;
        super();
        this.c = w0;
        this.e = navigationBarTemplate0;
        this.i = e0;
        this.d = p0;
        this.h = q0;
        this.f = v;
        this.g = v1;
    }

    public r0(HomeQuickIconType homeQuickIconType0, List list0, int v, l l0, a a0, l l1, int v1) {
        this.b = 7;
        super();
        this.c = homeQuickIconType0;
        this.d = list0;
        this.f = v;
        this.e = l0;
        this.h = a0;
        this.i = l1;
        this.g = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).getClass();
                z0.a(((w)this.c), ((p)this.d), ((q)this.h), ((androidx.compose.runtime.internal.a)this.i), ((p)this.e), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                bd.h.OtableExploreInfo(((w)this.c), ((OtableRankingInfoModel)this.h), ((OtableExploreItem)this.i), ((p)this.d), ((p)this.e), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                md.b.OtablePopularPostListItem(((w)this.c), ((OtablePopularPost)this.d), ((l)this.e), ((l)this.h), ((l)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 3: {
                ((Integer)object1).getClass();
                PopularTableItemListScreenKt.a(((w)this.c), ((b)this.d), ((PopularCard)this.e), this.f, ((l)this.h), ((List)this.i), ((o)object0), (this.g | 1) & -920350135 | ((0x24924924 & (this.g | 1)) >> 1 | 306783378 & (this.g | 1)) | (306783378 & (this.g | 1)) << 1 & (0x24924924 & (this.g | 1)));
                return L.INSTANCE;
            }
            case 4: {
                ((Integer)object1).intValue();
                k.CafeAd(((w)this.c), ((g)this.d), ((i)this.e), ((q)this.h), ((q)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 5: {
                ((Integer)object1).intValue();
                CafeTooltipPopupKt.CafeTooltipInfoBox(((w)this.c), ((a)this.h), ((p)this.d), ((p)this.e), ((p)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 6: {
                ((Integer)object1).intValue();
                c1.NavigationScaffold(((w)this.c), ((NavigationBarTemplate)this.e), ((e)this.i), ((p)this.d), ((q)this.h), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 7: {
                ((Integer)object1).intValue();
                b0.e(((HomeQuickIconType)this.c), ((List)this.d), this.f, ((l)this.e), ((a)this.h), ((l)this.i), ((o)object0), (this.g | 1) & -920350135 | ((0x24924924 & (this.g | 1)) >> 1 | 306783378 & (this.g | 1)) | (306783378 & (this.g | 1)) << 1 & (0x24924924 & (this.g | 1)));
                return L.INSTANCE;
            }
            case 8: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.composable.b.OcafeProfileJoinedTablesContent(((w)this.c), ((Tc.l)this.d), ((LazyListState)this.e), ((a)this.h), ((l)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 9: {
                ((Integer)object1).intValue();
                n.OtableSearchCommentResultScreen(((w)this.c), ((j)this.d), ((CafeScrollableState)this.e), ((a)this.h), ((l)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 10: {
                ((Integer)object1).intValue();
                A.OtableSearchPostResultScreen(((w)this.c), ((G)this.d), ((CafeScrollableState)this.e), ((a)this.h), ((l)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                y.WriteSelectTableSearchItemList(((w)this.c), ((String)this.e), ((WriteSelectTableItem)this.h), ((LazyListState)this.i), ((p)this.d), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
        }
    }
}

