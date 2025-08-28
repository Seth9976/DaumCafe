package Fa;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.O0;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import bd.h;
import kotlin.L;
import ld.c;
import net.daum.android.cafe.activity.popular.adapter.b;
import net.daum.android.cafe.model.popular.PopularContent;
import net.daum.android.cafe.v5.domain.model.RankingChangedModel;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.Notice;
import net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail;
import net.daum.android.cafe.v5.presentation.model.OtableExploreNewPostItem;
import net.daum.android.cafe.v5.presentation.model.RecommendTablePost;
import net.daum.android.cafe.v5.presentation.model.home.HomeAdItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HotPlaceArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.i;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.s;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.N;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.J;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.OcafeProfileCertifiedScreenKt;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.OcafeProfileCertifiedViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable.d;
import net.daum.android.cafe.v5.presentation.screen.otable.home.latest.D;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.n;
import net.daum.android.cafe.v5.presentation.screen.otable.search.f;

public final class k implements p {
    public final int b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;

    public k(int v, Object object0, l l0, int v1, int v2) {
        this.b = v2;
        this.c = v;
        this.e = object0;
        this.f = l0;
        this.d = v1;
        super();
    }

    public k(Object object0, int v, Object object1, int v1, int v2) {
        this.b = v2;
        this.e = object0;
        this.c = v;
        this.f = object1;
        this.d = v1;
        super();
    }

    public k(Object object0, Object object1, int v, int v1, int v2) {
        this.b = v2;
        this.e = object0;
        this.f = object1;
        this.c = v;
        this.d = v1;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        o o0 = (o)object0;
        Integer integer0 = (Integer)object1;
        switch(this.b) {
            case 0: {
                integer0.intValue();
                ((m)this.e).ComposeView(((i)this.f), this.c, o0, (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 1: {
                integer0.intValue();
                ((A)this.e).ComposeView(((PopularContent)this.f), this.c, o0, (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 2: {
                integer0.intValue();
                ((C)this.e).ComposeView(((b)this.f), this.c, o0, (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 3: {
                integer0.intValue();
                Q.PopularNotiListItem(((PopularContent)this.e), this.c, ((l)this.f), o0, (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 4: {
                integer0.intValue();
                ((T)this.e).ComposeView(((L)this.f), this.c, o0, (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 5: {
                integer0.getClass();
                h.c(((w)this.e), this.c, ((RankingChangedModel)this.f), o0, (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 6: {
                integer0.intValue();
                bd.k.OcafeTableExploreNewPost(((w)this.e), ((OtableExploreNewPostItem)this.f), o0, (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 7: {
                integer0.intValue();
                c.OtableLatestAdListItem(((w)this.e), ((AdItem)this.f), o0, (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 8: {
                integer0.getClass();
                net.daum.android.cafe.v5.presentation.screen.composable.common.w.b(((O0)this.e), ((q)this.f), o0, (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 9: {
                integer0.intValue();
                net.daum.android.cafe.v5.presentation.screen.composable.ocafe.p.OcafePostThumbnailItem(((w)this.e), ((OcafePostThumbnail)this.f), o0, (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 10: {
                integer0.getClass();
                net.daum.android.cafe.v5.presentation.screen.drawer.A.a(((String)this.e), ((q)this.f), o0, (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 11: {
                integer0.intValue();
                s.SideMenuCircleImage(((w)this.e), this.f, o0, (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 12: {
                integer0.intValue();
                net.daum.android.cafe.v5.presentation.screen.home.composable.item.p.HomeAdLIstItem(((HomeAdItem)this.e), ((a)this.f), o0, (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 13: {
                integer0.intValue();
                N.d(this.c, ((HotPlaceArticle)this.e), ((l)this.f), o0, (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 14: {
                integer0.intValue();
                b0.n(((HomeQuickIconsItem)this.e), this.c, ((l)this.f), o0, (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 15: {
                integer0.intValue();
                J.RecommendTopicTableListItem(((w)this.e), ((RecommendTablePost)this.f), o0, (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 16: {
                integer0.intValue();
                OcafeProfileCertifiedScreenKt.OcafeProfileCertifiedScreenRoute(((OcafeProfileCertifiedViewModel)this.e), ((a)this.f), o0, (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 17: {
                integer0.intValue();
                d.CommentTableText(((w)this.e), ((String)this.f), o0, (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 18: {
                integer0.intValue();
                D.a(((w)this.e), ((Notice)this.f), o0, (this.c | 1) & -920350135 | ((0x24924924 & (this.c | 1)) >> 1 | 306783378 & (this.c | 1)) | (306783378 & (this.c | 1)) << 1 & (0x24924924 & (this.c | 1)), this.d);
                return L.INSTANCE;
            }
            case 19: {
                integer0.intValue();
                n.b(this.c, ((f)this.e), ((l)this.f), o0, (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            default: {
                integer0.intValue();
                net.daum.android.cafe.v5.presentation.screen.otable.search.composable.A.b(this.c, ((net.daum.android.cafe.v5.presentation.screen.otable.search.i)this.e), ((l)this.f), o0, (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
        }
    }
}

