package Vc;

import U7.l;
import java.util.Map;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.SearchType;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.a;
import net.daum.android.cafe.external.tiara.c;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.model.InitNotice;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.home.HomeAllCafePopularArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeBanner;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HotPlaceArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeMyCafePopularArticleItem.Article;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconType;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.CafeBoardQuickIcon;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.CafeQuickIcon;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.TableQuickIcon;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Cafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.CafeArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FanCafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FandomCafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTablePost;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class e implements l {
    public final int b;
    public final l c;
    public final n d;

    public e(l l0, n n0, int v) {
        this.b = v;
        this.c = l0;
        this.d = n0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((InitNotice)object0), "it");
                x x0 = new x(((InitNotice)object0));
                this.c.invoke(x0);
                TiaraSectionKt.clickCode$default(this.d, Layer.notice_title, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((HomeBanner)object0), "it");
                o o0 = new o(((HomeBanner)object0).getUrl());
                this.c.invoke(o0);
                TiaraSectionKt.clickCode$default(this.d, Layer.main_banner, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((HomeQuickIconType)object0), "it");
                M m0 = new M(((HomeQuickIconType)object0));
                this.c.invoke(m0);
                Layer layer0 = ((HomeQuickIconType)object0).getTiaraLayer();
                TiaraSectionKt.clickCode$default(this.d, layer0, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((QuickIcon)object0), "it");
                l l0 = this.c;
                n n0 = this.d;
                if(((QuickIcon)object0) instanceof CafeBoardQuickIcon) {
                    l0.invoke(new r(((CafeBoardQuickIcon)(((QuickIcon)object0))).getGrpCode(), ((CafeBoardQuickIcon)(((QuickIcon)object0))).getFldId()));
                    TiaraSectionKt.clickCode$default(n0, Layer.board_shortcut, null, null, null, 14, null);
                    return L.INSTANCE;
                }
                if(((QuickIcon)object0) instanceof CafeQuickIcon) {
                    l0.invoke(new p(((CafeQuickIcon)(((QuickIcon)object0))).getGrpCode(), ((CafeQuickIcon)(((QuickIcon)object0))).getGrpName()));
                    TiaraSectionKt.clickCode$default(n0, Layer.cafe_shortcut, null, null, null, 14, null);
                    return L.INSTANCE;
                }
                if(((QuickIcon)object0) instanceof TableQuickIcon) {
                    l0.invoke(new E(((TableQuickIcon)(((QuickIcon)object0))).getTableId()));
                    TiaraSectionKt.clickCode$default(n0, Layer.table_shortcut, null, null, null, 14, null);
                }
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((HomeQuickIconType)object0), "it");
                w w0 = new w((((HomeQuickIconType)object0) == HomeQuickIconType.TABLE ? MainTab.OCAFE : MainTab.MY_CAFE));
                this.c.invoke(w0);
                n n1 = this.d;
                if(Vc.l.$EnumSwitchMapping$0[((HomeQuickIconType)object0).ordinal()] == 1) {
                    TiaraSectionKt.clickCode$default(n1, Layer.browse_table_btn, null, null, null, 14, null);
                    return L.INSTANCE;
                }
                TiaraSectionKt.clickCode$default(n1, Layer.browse_cafe_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 5: {
                A.checkNotNullParameter(((HomeQuickIconType)object0), "it");
                Vc.n n2 = new Vc.n(((HomeQuickIconType)object0));
                this.c.invoke(n2);
                TiaraSectionKt.clickCode$default(this.d, Layer.edit_shortcut_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 6: {
                A.checkNotNullParameter(((HomeAllCafePopularArticle)object0), "it");
                z z0 = new z(((HomeAllCafePopularArticle)object0).getGrpCode(), ((HomeAllCafePopularArticle)object0).getFldId(), ((HomeAllCafePopularArticle)object0).getDataId());
                this.c.invoke(z0);
                TiaraSectionKt.clickCode$default(this.d, Layer.realtime_popular_post, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 7: {
                A.checkNotNullParameter(((Keyword)object0), "it");
                C c1 = new C(((Keyword)object0).getTerm());
                this.c.invoke(c1);
                TiaraSectionKt.clickCode(this.d, Layer.trend_keyword, ((Keyword)object0).getTerm(), SearchType.trend);
                return L.INSTANCE;
            }
            case 8: {
                long v = (long)(((Long)object0));
                E e0 = new E(v);
                this.c.invoke(e0);
                Map map0 = new a().tableId(String.valueOf(v)).build();
                TiaraSectionKt.clickCode$default(this.d, Layer.recommend_table_title_2, null, null, map0, 6, null);
                return L.INSTANCE;
            }
            case 9: {
                A.checkNotNullParameter(((HomeRecommendTablePost)object0), "it");
                G g0 = new G(((HomeRecommendTablePost)object0).getTableId(), ((HomeRecommendTablePost)object0).getPostId());
                this.c.invoke(g0);
                TiaraSectionKt.clickCode$default(this.d, Layer.recommend_table_post_2, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 10: {
                A.checkNotNullParameter(((Cafe)object0), "it");
                p p0 = new p(((Cafe)object0).getGrpCode(), ((Cafe)object0).getGrpId());
                this.c.invoke(p0);
                TiaraSectionKt.clickCode$default(this.d, Layer.recommend_cafe_title, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 11: {
                A.checkNotNullParameter(((HotPlaceArticle)object0), "it");
                q q0 = new q(((HotPlaceArticle)object0).getGrpCode(), ((HotPlaceArticle)object0).getFldId(), ((HotPlaceArticle)object0).getDataId());
                this.c.invoke(q0);
                TiaraSectionKt.clickCode$default(this.d, Layer.hotplace_post, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 12: {
                A.checkNotNullParameter(((CafeArticle)object0), "it");
                u u0 = new u(((CafeArticle)object0).getGrpCode(), ((CafeArticle)object0).getFldId(), ((CafeArticle)object0).getDataId());
                this.c.invoke(u0);
                TiaraSectionKt.clickCode$default(this.d, Layer.recommend_cafe_post, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 13: {
                A.checkNotNullParameter(((FanCafe)object0), "it");
                p p1 = new p(((FanCafe)object0).getGrpCode(), ((FanCafe)object0).getGrpId());
                this.c.invoke(p1);
                TiaraSectionKt.clickCode$default(this.d, Layer.fancafe_recommend, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 14: {
                A.checkNotNullParameter(((FandomCafe)object0), "it");
                p p2 = new p(((FandomCafe)object0).getGrpCode(), ((FandomCafe)object0).getGrpId());
                this.c.invoke(p2);
                TiaraSectionKt.clickCode$default(this.d, Layer.fancafe_title, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 15: {
                A.checkNotNullParameter(((HotPlaceArticle)object0), "it");
                s s0 = new s(((HotPlaceArticle)object0).getGrpCode(), ((HotPlaceArticle)object0).getFldId(), ((HotPlaceArticle)object0).getDataId());
                this.c.invoke(s0);
                TiaraSectionKt.clickCode$default(this.d, Layer.hotplace_comment, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 16: {
                A.checkNotNullParameter(((Article)object0), "it");
                q q1 = new q(((Article)object0).getGrpCode(), ((Article)object0).getFldId(), ((Article)object0).getDataId());
                this.c.invoke(q1);
                TiaraSectionKt.clickCode$default(this.d, Layer.cafe_popular_post, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 17: {
                A.checkNotNullParameter(((Article)object0), "it");
                s s1 = new s(((Article)object0).getGrpCode(), ((Article)object0).getFldId(), ((Article)object0).getDataId());
                this.c.invoke(s1);
                TiaraSectionKt.clickCode$default(this.d, Layer.cafe_popular_comment, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 18: {
                A.checkNotNullParameter(((net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Article)object0), "it");
                B b0 = new B(((net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Article)object0).getSchemeUrl());
                this.c.invoke(b0);
                TiaraSectionKt.clickCode$default(this.d, Layer.category_post_2, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 19: {
                A.checkNotNullParameter(((String)object0), "it");
                this.c.invoke(((String)object0));
                c c2 = new c(null, null, null, null, null, null, null, null, null, null, null, "search_directly", ((String)object0), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFE7FF, null);
                net.daum.android.cafe.external.tiara.s.clickUserAction$default(this.d, null, Layer.shot_keyword_btn, c2, 1, null);
                return L.INSTANCE;
            }
            case 20: {
                A.checkNotNullParameter(((LatestPost)object0), "it");
                net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.r r0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.r(((LatestPost)object0));
                this.c.invoke(r0);
                String s2 = String.valueOf(((LatestPost)object0).getTableId());
                String s3 = ((LatestPost)object0).getPostId();
                Integer integer0 = ((LatestPost)object0).getIndex();
                c c3 = new c(null, null, null, null, null, null, null, null, null, s2, s3, "favorite_table_feed", null, null, (integer0 == null ? null : integer0.toString()), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB1FF, null);
                net.daum.android.cafe.external.tiara.s.clickUserAction(this.d, Page.favorite_table_feed, Layer.enter_post_view, c3);
                return L.INSTANCE;
            }
            case 21: {
                A.checkNotNullParameter(((LatestPost)object0), "it");
                net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.u u1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.u(((LatestPost)object0));
                this.c.invoke(u1);
                c c4 = new c(null, null, null, null, null, null, null, null, null, String.valueOf(((LatestPost)object0).getTableId()), ((LatestPost)object0).getPostId(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFF9FF, null);
                net.daum.android.cafe.external.tiara.s.clickUserAction(this.d, Page.favorite_table_feed, Layer.post_recommend_btn, c4);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((String)object0), "it");
                this.c.invoke(((String)object0));
                c c0 = new c(null, null, null, null, null, null, null, null, null, null, null, "search_recent_list", ((String)object0), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFE7FF, null);
                net.daum.android.cafe.external.tiara.s.clickUserAction$default(this.d, null, Layer.shot_keyword_btn, c0, 1, null);
                return L.INSTANCE;
            }
        }
    }
}

