package Ca;

import F9.d;
import Fa.O;
import Fa.P;
import Tc.v;
import U7.a;
import U7.l;
import U7.p;
import Vc.a0;
import Vc.m;
import Vc.o0;
import Vc.z0;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.U2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import hd.i;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.coroutines.CombinedContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.coroutines.k;
import kotlin.jvm.internal.A;
import kotlin.t;
import net.daum.android.cafe.activity.notice.B;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.apphome.AppHomeItem;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.model.popular.PopularContent;
import net.daum.android.cafe.v5.presentation.model.home.HomeItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.None;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;

public final class b implements p {
    public final int b;

    public b(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                B b0 = new B(true, false, false, false, 14, null);
                Object object2 = ((s)(((o)object0))).rememberedValue();
                n n0 = o.Companion;
                if(object2 == n0.getEmpty()) {
                    object2 = new c(0);
                    ((s)(((o)object0))).updateRememberedValue(object2);
                }
                Object object3 = ((s)(((o)object0))).rememberedValue();
                if(object3 == n0.getEmpty()) {
                    object3 = new c(1);
                    ((s)(((o)object0))).updateRememberedValue(object3);
                }
                j.MyNoticeNavigationBar(b0, ((a)object2), ((a)object3), ((s)(((o)object0))), 0x1B0);
                return L.INSTANCE;
            }
            case 1: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                Fa.j.PopularAdBannerPlaceholder(((o)object0), 0);
                return L.INSTANCE;
            }
            case 2: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                P.PopularMoreProgressCardItem(((o)object0), 0);
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((PopularContent)object1), "item");
                Long long0 = ((PopularContent)object1).getTableId();
                String s = ((PopularContent)object1).getPostId();
                return new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, null, ((PopularContent)object1).title, null, null, (long0 == null ? null : long0.toString()), s, null, null, null, String.valueOf(((int)(((Integer)object0)))), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB9BF, null);
            }
            case 4: {
                return (int)(((Comment)object0).seq - ((Comment)object1).seq);
            }
            case 5: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                List list0 = h0.emptyList();
                Object object4 = ((s)(((o)object0))).rememberedValue();
                if(object4 == o.Companion.getEmpty()) {
                    object4 = new d(14);
                    ((s)(((o)object0))).updateRememberedValue(object4);
                }
                m.HomeHeaderContent(list0, false, ((l)object4), ((s)(((o)object0))), 438);
                return L.INSTANCE;
            }
            case 6: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
                U2 u20 = TopAppBarDefaults.INSTANCE.exitUntilCollapsedScrollBehavior(null, null, null, null, ((o)object0), TopAppBarDefaults.$stable << 12, 15);
                LazyListState lazyListState0 = LazyListStateKt.rememberLazyListState(0, 0, ((o)object0), 0, 3);
                Tc.n n1 = new Tc.n(null, null, 3, null);
                Object object5 = ((s)(((o)object0))).rememberedValue();
                if(object5 == o.Companion.getEmpty()) {
                    object5 = new d(16);
                    ((s)(((o)object0))).updateRememberedValue(object5);
                }
                a0.HomeListContent(w0, u20, lazyListState0, n1, "", false, true, ((l)object5), ((s)(((o)object0))), 0xDB6006, 0);
                return L.INSTANCE;
            }
            case 7: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                Object object6 = ((s)(((o)object0))).rememberedValue();
                if(object6 == o.Companion.getEmpty()) {
                    object6 = new d(15);
                    ((s)(((o)object0))).updateRememberedValue(object6);
                }
                a0.access$HomeErrorContent(((l)object6), ((s)(((o)object0))), 6);
                return L.INSTANCE;
            }
            case 8: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TextKt.Text--4IGK_g("앱홈 마이그레이션 리셋", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 6, 0, 0x1FFFE);
                return L.INSTANCE;
            }
            case 9: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                boolean z = androidx.compose.foundation.A.isSystemInDarkTheme(((o)object0), 0);
                Object object7 = ((s)(((o)object0))).rememberedValue();
                if(object7 == o.Companion.getEmpty()) {
                    object7 = new d(17);
                    ((s)(((o)object0))).updateRememberedValue(object7);
                }
                o0.HomeNavigationBar(z, true, true, false, ((l)object7), ((s)(((o)object0))), 28080, 0);
                return L.INSTANCE;
            }
            case 10: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                i1.Spacer(SizeKt.height-3ABfNKs(w.Companion, z0.getDefaultTopExpendedHeight()), ((o)object0), 6);
                return L.INSTANCE;
            }
            case 11: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                None homeTopItem$None0 = None.INSTANCE;
                Object object8 = ((s)(((o)object0))).rememberedValue();
                if(object8 == o.Companion.getEmpty()) {
                    object8 = new c(5);
                    ((s)(((o)object0))).updateRememberedValue(object8);
                }
                z0.HomeTopContent(homeTopItem$None0, true, true, ((a)object8), ((s)(((o)object0))), 3510);
                return L.INSTANCE;
            }
            case 12: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((HomeItem)object1), "item");
                return ((HomeItem)object1).getContentType();
            }
            case 13: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafePagingLazyColumn");
                A.checkNotNullParameter(((v)object1), "it");
                LazyListScope.item$default(((LazyListScope)object0), null, null, Vc.b.INSTANCE.getLambda$2070048226$app_prodRelease(), 3, null);
                return L.INSTANCE;
            }
            case 14: {
                ((Long)object0).longValue();
                A.checkNotNullParameter(((FavoriteState)object1), "<unused var>");
                return L.INSTANCE;
            }
            case 15: {
                ((Long)object0).longValue();
                A.checkNotNullParameter(((FavoriteState)object1), "<unused var>");
                return L.INSTANCE;
            }
            case 16: {
                ((Long)object0).longValue();
                A.checkNotNullParameter(((FavoriteState)object1), "<unused var>");
                return L.INSTANCE;
            }
            case 17: {
                ((Long)object0).longValue();
                A.checkNotNullParameter(((FavoriteState)object1), "<unused var>");
                return L.INSTANCE;
            }
            case 18: {
                A.checkNotNullParameter(((androidx.compose.runtime.saveable.l)object0), "$this$listSaver");
                A.checkNotNullParameter(((i)object1), "it");
                return h0.listOf(new Object[]{((i)object1).getQuery().getText(), Boolean.valueOf(((i)object1).getHasFocus())});
            }
            case 19: {
                return CombinedContext.a(((String)object0), ((k)object1));
            }
            case 20: {
                A.checkNotNullParameter(((kotlin.coroutines.m)object0), "acc");
                A.checkNotNullParameter(((k)object1), "element");
                kotlin.coroutines.m m0 = ((kotlin.coroutines.m)object0).minusKey(((k)object1).getKey());
                EmptyCoroutineContext emptyCoroutineContext0 = EmptyCoroutineContext.INSTANCE;
                if(m0 != emptyCoroutineContext0) {
                    f f0 = g.Key;
                    g g0 = (g)m0.get(f0);
                    if(g0 == null) {
                        return new CombinedContext(m0, ((k)object1));
                    }
                    kotlin.coroutines.m m1 = m0.minusKey(f0);
                    return m1 == emptyCoroutineContext0 ? new CombinedContext(((k)object1), g0) : new CombinedContext(new CombinedContext(m1, ((k)object1)), g0);
                }
                return (k)object1;
            }
            case 21: {
                return t.to(object0, object1);
            }
            case 22: {
                return t.to(object0, object1);
            }
            case 23: {
                A.checkNotNullParameter(((Articles)object0), "n");
                A.checkNotNullParameter(((Articles)object1), "r");
                return new androidx.core.util.g(((Articles)object0), ((Articles)object1));
            }
            case 24: {
                int v = (((AppHomeItem)object0).getLocationY() - ((AppHomeItem)object1).getLocationY()) * 10;
                if(v == 0) {
                    v = ((AppHomeItem)object0).getLocationX() - ((AppHomeItem)object1).getLocationX();
                }
                return v;
            }
            case 25: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                P.PopularMoreProgressCardItem(((o)object0), 0);
                return L.INSTANCE;
            }
            case 26: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                PopularContent popularContent0 = new PopularContent("한국", 1, "Uzlo", "ssaumjil", "LnOm", "1580001", "https://t1.daumcdn.net/cafe_image/brunche/banner/brunche1f2f2 2.png", "이종격투기", "Y", "https://www.daum.net/", "#FAF58C", null, "출처 : https://www.instagram.com/p/CtyuZUSS8pl/?igshid=MzRlODBiNWFlZA==", "20160201", h0.emptyList(), "", null, null, null, 0x70000, null);
                Object object9 = ((s)(((o)object0))).rememberedValue();
                if(object9 == o.Companion.getEmpty()) {
                    object9 = new bd.a(25);
                    ((s)(((o)object0))).updateRememberedValue(object9);
                }
                O.PopularImageListItem(null, popularContent0, false, 0, ((l)object9), ((s)(((o)object0))), 0x6D80, 1);
                return L.INSTANCE;
            }
            case 27: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((PopularCard)object1), "item");
                return String.valueOf(((PopularCard)object1).getContent().getRnum());
            }
            case 28: {
                A.checkNotNullParameter(((PopularCard)object1), "item");
                Long long1 = ((PopularCard)object1).getContent().getTableId();
                String s1 = ((PopularCard)object1).getContent().getPostId();
                return new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, null, ((PopularCard)object1).getContent().title, null, null, (long1 == null ? null : long1.toString()), s1, null, null, null, String.valueOf(((int)(((Integer)object0)))), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB9BF, null);
            }
            default: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                HomeTrendKeywordItem homeTrendKeywordItem0 = new HomeTrendKeywordItem(h0.listOf(new Keyword[]{new Keyword("발렌타인데이", true, 0, 4, null), new Keyword("발렌타인데이", false, 0, 4, null), new Keyword("발렌타인데이", true, 0, 4, null), new Keyword("발렌타인데이", false, 0, 4, null)}), "2024061110", false);
                net.daum.android.cafe.activity.search.main.l.SearchTrendList(w.Companion, homeTrendKeywordItem0, null, ((o)object0), 6, 4);
                return L.INSTANCE;
            }
        }
    }
}

