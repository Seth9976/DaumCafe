package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import Sc.a;
import U7.l;
import U7.p;
import Wc.t;
import Z.k;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.text.S;
import androidx.compose.ui.w;
import cd.g;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Y0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryTypeModel;
import net.daum.android.cafe.v5.presentation.model.ContentSummary;
import net.daum.android.cafe.v5.presentation.model.RecommendTablePost;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Article;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Category;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.CategoryAndArticles;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HomeHotPlace;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HotPlaceArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeMyCafePopularArticleItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconType;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.HomeQuickIconsType;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Cafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.CafeArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Recommend;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FanCafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FandomCafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTable;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTableItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTablePost;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTooltipPopupKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.I;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.H;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationBarKt;

public final class c implements p {
    public final int b;

    public c(int v) {
        this.b = v;
        super();
    }

    private final Object a(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        TextKt.Text--4IGK_g("테이블 입장 - ID", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 6, 0, 0x1FFFE);
        return L.INSTANCE;
    }

    private final Object b(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        TextKt.Text--4IGK_g(k.stringResource(Z0.OcafeMainFragment_shot_search, ((o)object0), 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 0, 0, 0x1FFFE);
        return L.INSTANCE;
    }

    private final Object c(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        TextKt.Text--4IGK_g("(dev only) 일일 개설 제한된 계정으로 설정", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 6, 0, 0x1FFFE);
        return L.INSTANCE;
    }

    private final Object d(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        TextKt.Text--4IGK_g("(dev only) 전체 개설 제한된 계정으로 설정", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 6, 0, 0x1FFFE);
        return L.INSTANCE;
    }

    private final Object e(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        TextKt.Text--4IGK_g("(dev only) 테이블 개설 제한 없는 계정으로 설정", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 6, 0, 0x1FFFE);
        return L.INSTANCE;
    }

    private final Object f(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        Object object2 = ((s)(((o)object0))).rememberedValue();
        if(object2 == o.Companion.getEmpty()) {
            object2 = new i(11);
            ((s)(((o)object0))).updateRememberedValue(object2);
        }
        OcafeMainNavigationBarKt.OcafeMainNavigationBar(null, true, true, true, 0.0f, ((l)object2), ((s)(((o)object0))), 0x36DB6, 0);
        return L.INSTANCE;
    }

    private final Object g(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        H.OcafeRecommendFeedbackLayout(null, 999, ((o)object0), 0x30, 1);
        return L.INSTANCE;
    }

    private final Object h(Object object0, Object object1) {
        ((Integer)object0).intValue();
        A.checkNotNullParameter(((cd.l)object1), "item");
        Object object2 = null;
        if(((cd.l)object1) instanceof g) {
            String s = String.valueOf(((g)(((cd.l)object1))).getPost().getTableId());
            String s1 = ((g)(((cd.l)object1))).getPost().getPostId();
            String s2 = ((g)(((cd.l)object1))).getPost().getTitle();
            Integer integer0 = ((g)(((cd.l)object1))).getPost().getIndex();
            if(integer0 != null) {
                object2 = integer0.toString();
            }
            return new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, null, s2, null, null, s, s1, null, null, null, ((String)object2), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB9BF, null);
        }
        return null;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t.HomeTitleEmoji(S0.ic_emoji_today, ((o)object0), 0);
                return L.INSTANCE;
            }
            case 1: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                HomeCategoryPopularArticleItem homeCategoryPopularArticleItem0 = new HomeCategoryPopularArticleItem("2024-08-20", f0.listOf(new a(new CategoryAndArticles(new Category(0L, HomeCategoryTypeModel.Cafe, "제목"), h0.listOf(new Article[]{new Article("카페이름", 0x270FL, "", "", "", "제목"), new Article("카페이름", 0x270FL, "", "", "", "제목"), new Article("카페이름", 0x270FL, "", "", "", "제목")})), null, 2, null)));
                Object object2 = ((s)(((o)object0))).rememberedValue();
                n n0 = o.Companion;
                if(object2 == n0.getEmpty()) {
                    object2 = new I(16);
                    ((s)(((o)object0))).updateRememberedValue(object2);
                }
                Object object3 = ((s)(((o)object0))).rememberedValue();
                if(object3 == n0.getEmpty()) {
                    object3 = new I(17);
                    ((s)(((o)object0))).updateRememberedValue(object3);
                }
                net.daum.android.cafe.v5.presentation.screen.home.composable.item.A.HomeCategoryPopularListItem(homeCategoryPopularArticleItem0, ((l)object2), ((l)object3), ((s)(((o)object0))), 0x1B0);
                return L.INSTANCE;
            }
            case 2: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t.HomeTitleEmoji(S0.ic_emoji_hot_place, ((o)object0), 0);
                return L.INSTANCE;
            }
            case 3: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), androidx.compose.ui.g.Companion.getStart(), ((o)object0), 0);
                int v = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object0), 0);
                androidx.compose.runtime.F f0 = ((s)(((o)object0))).getCurrentCompositionLocalMap();
                w w0 = androidx.compose.ui.n.materializeModifier(((s)(((o)object0))), w.Companion);
                f f1 = androidx.compose.ui.node.g.Companion;
                U7.a a0 = f1.getConstructor();
                if(((s)(((o)object0))).getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                ((s)(((o)object0))).startReusableNode();
                if(((s)(((o)object0))).getInserting()) {
                    ((s)(((o)object0))).createNode(a0);
                }
                else {
                    ((s)(((o)object0))).useNode();
                }
                o o0 = Updater.constructor-impl(((s)(((o)object0))));
                p p0 = z.e(f1, o0, n00, o0, f0);
                if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v)) {
                    z.w(v, ((s)o0), v, p0);
                }
                Updater.set-impl(((s)o0), w0, f1.getSetModifier());
                HomeHotPlaceItem homeHotPlaceItem0 = new HomeHotPlaceItem(16, f0.listOf(new HomeHotPlace("핫플", h0.listOf(new HotPlaceArticle[]{new HotPlaceArticle("", "", "", "제목", "게시판", "9123"), new HotPlaceArticle("", "", "", "제목", "게시판", "9124"), new HotPlaceArticle("", "", "", "제목", "게시판", "9124"), new HotPlaceArticle("", "", "", "제목", "게시판", "9124"), new HotPlaceArticle("", "", "", "제목", "게시판", "9124"), new HotPlaceArticle("", "", "", "제목", "게시판", "9124")}))));
                Object object4 = ((s)(((o)object0))).rememberedValue();
                n n1 = o.Companion;
                if(object4 == n1.getEmpty()) {
                    object4 = new I(18);
                    ((s)(((o)object0))).updateRememberedValue(object4);
                }
                Object object5 = ((s)(((o)object0))).rememberedValue();
                if(object5 == n1.getEmpty()) {
                    object5 = new I(19);
                    ((s)(((o)object0))).updateRememberedValue(object5);
                }
                Object object6 = ((s)(((o)object0))).rememberedValue();
                if(object6 == n1.getEmpty()) {
                    object6 = new e(15);
                    ((s)(((o)object0))).updateRememberedValue(object6);
                }
                Object object7 = ((s)(((o)object0))).rememberedValue();
                if(object7 == n1.getEmpty()) {
                    object7 = new e(14);
                    ((s)(((o)object0))).updateRememberedValue(object7);
                }
                N.HomeHotPlaceListItem(homeHotPlaceItem0, ((l)object4), ((l)object5), ((U7.a)object6), ((U7.a)object7), ((s)(((o)object0))), 28080);
                ((s)(((o)object0))).endNode();
                return L.INSTANCE;
            }
            case 4: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t.HomeTitleEmoji(S0.ic_emoji_hot, ((o)object0), 0);
                return L.INSTANCE;
            }
            case 5: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                HomeMyCafePopularArticleItem homeMyCafePopularArticleItem0 = new HomeMyCafePopularArticleItem("", "", "카페 이름", h0.emptyList());
                Object object8 = ((s)(((o)object0))).rememberedValue();
                n n2 = o.Companion;
                if(object8 == n2.getEmpty()) {
                    object8 = new e(16);
                    ((s)(((o)object0))).updateRememberedValue(object8);
                }
                Object object9 = ((s)(((o)object0))).rememberedValue();
                if(object9 == n2.getEmpty()) {
                    object9 = new I(20);
                    ((s)(((o)object0))).updateRememberedValue(object9);
                }
                Object object10 = ((s)(((o)object0))).rememberedValue();
                if(object10 == n2.getEmpty()) {
                    object10 = new I(21);
                    ((s)(((o)object0))).updateRememberedValue(object10);
                }
                Q.HomeMyCafePopularArticleListItem(homeMyCafePopularArticleItem0, ((U7.a)object8), ((l)object9), ((l)object10), ((s)(((o)object0))), 0xDB0);
                return L.INSTANCE;
            }
            case 6: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TextKt.Text--4IGK_g(k.stringResource(Z0.HomeFragment_display_criteria, ((o)object0), 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 0, 0, 0x1FFFE);
                return L.INSTANCE;
            }
            case 7: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                Map map0 = G0.mapOf(new Pair[]{kotlin.t.to(HomeQuickIconType.ALL, h0.emptyList()), kotlin.t.to(HomeQuickIconType.CAFE, h0.emptyList()), kotlin.t.to(HomeQuickIconType.TABLE, h0.emptyList())});
                HomeQuickIconsItem homeQuickIconsItem0 = new HomeQuickIconsItem(HomeQuickIconsType.FAVORITE, HomeQuickIconType.ALL, map0, 0);
                Object object11 = ((s)(((o)object0))).rememberedValue();
                n n3 = o.Companion;
                if(object11 == n3.getEmpty()) {
                    object11 = new I(23);
                    ((s)(((o)object0))).updateRememberedValue(object11);
                }
                Object object12 = ((s)(((o)object0))).rememberedValue();
                if(object12 == n3.getEmpty()) {
                    object12 = new I(24);
                    ((s)(((o)object0))).updateRememberedValue(object12);
                }
                Object object13 = ((s)(((o)object0))).rememberedValue();
                if(object13 == n3.getEmpty()) {
                    object13 = new e(18);
                    ((s)(((o)object0))).updateRememberedValue(object13);
                }
                Object object14 = ((s)(((o)object0))).rememberedValue();
                if(object14 == n3.getEmpty()) {
                    object14 = new I(25);
                    ((s)(((o)object0))).updateRememberedValue(object14);
                }
                Object object15 = ((s)(((o)object0))).rememberedValue();
                if(object15 == n3.getEmpty()) {
                    object15 = new I(22);
                    ((s)(((o)object0))).updateRememberedValue(object15);
                }
                b0.HomeQuickIconsListItem(homeQuickIconsItem0, ((l)object11), ((l)object12), ((U7.a)object13), ((l)object14), ((l)object15), ((s)(((o)object0))), 0x36DB0);
                return L.INSTANCE;
            }
            case 8: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t.HomeTitleEmoji(S0.ic_emoji_recommend_cafe, ((o)object0), 0);
                return L.INSTANCE;
            }
            case 9: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ArrayList arrayList0 = new ArrayList(5);
                for(int v1 = 0; v1 < 5; ++v1) {
                    ArrayList arrayList1 = new ArrayList(2);
                    for(int v2 = 0; v2 < 2; ++v2) {
                        ArrayList arrayList2 = new ArrayList(2);
                        for(int v3 = 0; v3 < 2; ++v3) {
                            arrayList2.add(new CafeArticle("https://t1.daumcdn.net/cafeattach/5sb4/47ee589159c09b4a7929ba84c17b8fc967e811c6", "문구때문에 출시 하루만에 발주 중지된 제품", "subdued20club", "1IHuH", "ReHf", "4985015"));
                        }
                        arrayList1.add(new Cafe("1IHuH", "subdued20club", "＊여성시대＊ 차분한 20대들의 알흠다운 공간", "＊여성시대＊ 차분한 20대들의 알흠다운 공간", "https://img1.daumcdn.net/thumb/C151x151/?fname=https://t1.daumcdn.net/cfile/cafe/9977B93D5A44899D30", "839907", "브론즈", 1, arrayList2));
                    }
                    arrayList0.add(new Recommend(0L, "유머", arrayList1));
                }
                HomeRecommendCafeItem homeRecommendCafeItem0 = new HomeRecommendCafeItem(arrayList0);
                Object object16 = ((s)(((o)object0))).rememberedValue();
                n n4 = o.Companion;
                if(object16 == n4.getEmpty()) {
                    object16 = new I(26);
                    ((s)(((o)object0))).updateRememberedValue(object16);
                }
                Object object17 = ((s)(((o)object0))).rememberedValue();
                if(object17 == n4.getEmpty()) {
                    object17 = new I(27);
                    ((s)(((o)object0))).updateRememberedValue(object17);
                }
                Object object18 = ((s)(((o)object0))).rememberedValue();
                if(object18 == n4.getEmpty()) {
                    object18 = new e(19);
                    ((s)(((o)object0))).updateRememberedValue(object18);
                }
                c0.HomeRecommendCafeListItem(homeRecommendCafeItem0, ((l)object16), ((l)object17), ((U7.a)object18), ((s)(((o)object0))), 0xDB0);
                return L.INSTANCE;
            }
            case 10: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t.HomeTitleEmoji(SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 0.0f, 0.0f, 3.0f, 7, null), 29.0f), Y0.ic_emoji_heart, ((o)object0), 6, 0);
                return L.INSTANCE;
            }
            case 11: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ArrayList arrayList3 = new ArrayList(3);
                for(int v4 = 0; v4 < 3; ++v4) {
                    arrayList3.add(new RecommendFanCafe(1, "첫 공식 팬카페 선정을 축하해요", new FanCafe("93I", "star1", "star1222222", "아이유", false, false, false, "http://i1.daumcdn.net/cfile104/image/993DB14B5B8625103AACDF")));
                }
                ArrayList arrayList4 = new ArrayList(3);
                for(int v5 = 0; v5 < 3; ++v5) {
                    arrayList4.add(new FandomCafe("1U5lA", "singer-minsoohyun", "가수 민수현(민낯) 공식 팬-카페", "민수현", "https://t1.daumcdn.net/cafeattach/1ZeZJ/9cd32a2e6a62a24125b4591dbc8de9cc51dc604c", 19, "브론즈", 20, false, true, true, "12759"));
                }
                ArrayList arrayList5 = new ArrayList(5);
                for(int v6 = 0; v6 < 5; ++v6) {
                    arrayList5.add(new StarArticle(0x30, new Date(), "175", "bHgd", "82major", "1ZXbX", "82MAJOR(에이티투메이저) 공식 팬카페", 10, "https://t1.daumcdn.net/cafeattach/1ZeZJ/9cd32a2e6a62a24125b4591dbc8de9cc51dc604c", false, "에이티투메이저", "2024-08-21", "바뀜"));
                }
                HomeRecommendFanCafeItem homeRecommendFanCafeItem0 = new HomeRecommendFanCafeItem(arrayList3, arrayList4, arrayList5);
                Object object19 = ((s)(((o)object0))).rememberedValue();
                n n5 = o.Companion;
                if(object19 == n5.getEmpty()) {
                    object19 = new I(28);
                    ((s)(((o)object0))).updateRememberedValue(object19);
                }
                Object object20 = ((s)(((o)object0))).rememberedValue();
                if(object20 == n5.getEmpty()) {
                    object20 = new I(29);
                    ((s)(((o)object0))).updateRememberedValue(object20);
                }
                Object object21 = ((s)(((o)object0))).rememberedValue();
                if(object21 == n5.getEmpty()) {
                    object21 = new i(0);
                    ((s)(((o)object0))).updateRememberedValue(object21);
                }
                Object object22 = ((s)(((o)object0))).rememberedValue();
                if(object22 == n5.getEmpty()) {
                    object22 = new e(20);
                    ((s)(((o)object0))).updateRememberedValue(object22);
                }
                net.daum.android.cafe.v5.presentation.screen.home.composable.item.f0.HomeRecommendFanCafeListItem(homeRecommendFanCafeItem0, ((l)object19), ((l)object20), ((l)object21), ((U7.a)object22), ((s)(((o)object0))), 28080);
                return L.INSTANCE;
            }
            case 12: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t.HomeTitleEmoji(S0.ic_emoji_table, ((o)object0), 0);
                return L.INSTANCE;
            }
            case 13: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ArrayList arrayList6 = new ArrayList(5);
                for(int v7 = 0; v7 < 5; ++v7) {
                    ArrayList arrayList7 = new ArrayList(3);
                    for(int v8 = 0; v8 < 3; ++v8) {
                        arrayList7.add(new HomeRecommendTablePost(new ContentSummary("모기곰\n태닝곰\n수박곰\n이 전에 나왔던 농담곰\n꿀벌곰\n근육곰", 0, "https://t1.daumcdn.net/table_attach/1002564832/58a6d172f6c28e8f3d03dfa1c227963bd8bbe133", null), "https://t1.daumcdn.net/table_attach/1002564832/58a6d172f6c28e8f3d03dfa1c227963bd8bbe133", "346368193342240000", 1002564832L, "완전 여름 그 자체인 농담곰 신상인형"));
                    }
                    arrayList6.add(new HomeRecommendTable(0x6A457626L, "클래식 이야기", "클래식 음악 소개나 공연 정보 올리는 테이블\n클래식 이야기해줄 클덕 대환영~ 편히 올려줘", "PUBLIC", "http://t1.daumcdn.net/table_attach/profile/034db422b8e6b6f3edf2d052e608f49e44a9c23a", null, "고급진 취미~ \uD83C\uDFB9 \uD83C\uDFBB ", "13193", "19", "137", arrayList7));
                }
                HomeRecommendTableItem homeRecommendTableItem0 = new HomeRecommendTableItem(arrayList6);
                Object object23 = ((s)(((o)object0))).rememberedValue();
                n n6 = o.Companion;
                if(object23 == n6.getEmpty()) {
                    object23 = new i(1);
                    ((s)(((o)object0))).updateRememberedValue(object23);
                }
                Object object24 = ((s)(((o)object0))).rememberedValue();
                if(object24 == n6.getEmpty()) {
                    object24 = new i(2);
                    ((s)(((o)object0))).updateRememberedValue(object24);
                }
                Object object25 = ((s)(((o)object0))).rememberedValue();
                if(object25 == n6.getEmpty()) {
                    object25 = new e(21);
                    ((s)(((o)object0))).updateRememberedValue(object25);
                }
                Object object26 = ((s)(((o)object0))).rememberedValue();
                if(object26 == n6.getEmpty()) {
                    object26 = new e(22);
                    ((s)(((o)object0))).updateRememberedValue(object26);
                }
                l0.HomeRecommendTableListItem(homeRecommendTableItem0, ((l)object23), ((l)object24), ((U7.a)object25), ((U7.a)object26), ((s)(((o)object0))), 28080);
                return L.INSTANCE;
            }
            case 14: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t.HomeTitleEmoji(S0.ic_emoji_fire, ((o)object0), 0);
                return L.INSTANCE;
            }
            case 15: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                n0 n01 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), androidx.compose.ui.g.Companion.getStart(), ((o)object0), 0);
                int v9 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object0), 0);
                androidx.compose.runtime.F f2 = ((s)(((o)object0))).getCurrentCompositionLocalMap();
                w w1 = androidx.compose.ui.n.materializeModifier(((s)(((o)object0))), w.Companion);
                f f3 = androidx.compose.ui.node.g.Companion;
                U7.a a1 = f3.getConstructor();
                if(((s)(((o)object0))).getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                ((s)(((o)object0))).startReusableNode();
                if(((s)(((o)object0))).getInserting()) {
                    ((s)(((o)object0))).createNode(a1);
                }
                else {
                    ((s)(((o)object0))).useNode();
                }
                o o1 = Updater.constructor-impl(((s)(((o)object0))));
                p p1 = z.e(f3, o1, n01, o1, f2);
                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v9)) {
                    z.w(v9, ((s)o1), v9, p1);
                }
                Updater.set-impl(((s)o1), w1, f3.getSetModifier());
                net.daum.android.cafe.v5.presentation.screen.home.composable.item.n0.HomeTrendKeywordPlaceholderListItem(((s)(((o)object0))), 0);
                HomeTrendKeywordItem homeTrendKeywordItem0 = new HomeTrendKeywordItem(h0.listOf(new Keyword[]{new Keyword("카페", true, 0, 4, null), new Keyword("카페", true, 0, 4, null), new Keyword("카페", true, 0, 4, null), new Keyword("카페", true, 0, 4, null), new Keyword("카페", true, 0, 4, null), new Keyword("카페", true, 0, 4, null)}), "2014010112", false);
                Object object27 = ((s)(((o)object0))).rememberedValue();
                n n7 = o.Companion;
                if(object27 == n7.getEmpty()) {
                    object27 = new e(23);
                    ((s)(((o)object0))).updateRememberedValue(object27);
                }
                Object object28 = ((s)(((o)object0))).rememberedValue();
                if(object28 == n7.getEmpty()) {
                    object28 = new i(3);
                    ((s)(((o)object0))).updateRememberedValue(object28);
                }
                net.daum.android.cafe.v5.presentation.screen.home.composable.item.n0.HomeTrendKeywordListItem(homeTrendKeywordItem0, ((U7.a)object27), ((l)object28), ((s)(((o)object0))), 0x1B0);
                ((s)(((o)object0))).endNode();
                return L.INSTANCE;
            }
            case 16: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((QuickIcon)object1), "<unused var>");
                return (Integer)object0;
            }
            case 17: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                s s0 = (s)(((o)object0));
                s0.startReplaceGroup(0x2C5CFFED);
                androidx.compose.ui.text.e e0 = new androidx.compose.ui.text.e(0, 1, null);
                s0.startReplaceGroup(0x2C5D0510);
                int v10 = e0.pushStyle(new S(ud.c.INSTANCE.getColors(s0, 6).getTooltipTextStyle1(s0, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0xFFFE, null));
                try {
                    e0.append(k.stringResource(Z0.Write_first_tooltip, s0, 0));
                }
                catch(Throwable throwable0) {
                    e0.pop(v10);
                    throw throwable0;
                }
                e0.pop(v10);
                s0.endReplaceGroup();
                androidx.compose.ui.text.i i0 = e0.toAnnotatedString();
                s0.endReplaceGroup();
                TextKt.Text-IbK3jfQ(i0, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, s0, 0, 0, 0x3FFFE);
                return L.INSTANCE;
            }
            case 18: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                CafeTooltipPopupKt.CafeTooltipBubbleBox-FkIzlsw(null, null, 0.0f, 0L, null, null, net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.a.a, ((o)object0), 0x180000, 0x3F);
                return L.INSTANCE;
            }
            case 19: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TextKt.Text--4IGK_g(k.stringResource(Z0.OcafeMainFragment_clear_ocafe_data_store, ((o)object0), 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 0, 0, 0x1FFFE);
                return L.INSTANCE;
            }
            case 20: {
                return this.a(object0, object1);
            }
            case 21: {
                return this.b(object0, object1);
            }
            case 22: {
                return this.c(object0, object1);
            }
            case 23: {
                return this.d(object0, object1);
            }
            case 24: {
                return this.e(object0, object1);
            }
            case 25: {
                return this.f(object0, object1);
            }
            case 26: {
                return this.g(object0, object1);
            }
            case 27: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((cd.l)object1), "item");
                return ((cd.l)object1).getContentType();
            }
            case 28: {
                return this.h(object0, object1);
            }
            default: {
                A.checkNotNullParameter(((RecommendTablePost)object1), "item");
                return new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, null, ((RecommendTablePost)object1).getTitle(), null, null, String.valueOf(((RecommendTablePost)object1).getTableId()), ((RecommendTablePost)object1).getPostId(), null, null, null, String.valueOf(((int)(((Integer)object0)))), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB9BF, null);
            }
        }
    }
}

