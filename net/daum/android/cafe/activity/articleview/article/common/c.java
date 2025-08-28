package net.daum.android.cafe.activity.articleview.article.common;

import L1.a;
import Q8.j;
import S8.b;
import S8.g;
import U7.l;
import U8.n;
import androidx.fragment.app.O;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.articleview.article.common.entity.ArticleBottomSheetMenuType;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import od.e;
import od.f;
import od.h;
import od.i;

public final class c implements l {
    public final int b;
    public final CafeArticleViewFragment c;

    public c(CafeArticleViewFragment cafeArticleViewFragment0, int v) {
        this.b = v;
        this.c = cafeArticleViewFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((List)object0), "it");
                cafeArticleViewFragment0.m().onResultGetCommentPhoto(((List)object0));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((od.l)object0), "it");
                cafeArticleViewFragment0.F.invoke(((od.l)object0));
                cafeArticleViewFragment0.getMainTabBarController().toggleOrGone(A.areEqual(((od.l)object0), i.INSTANCE));
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((ArticleBottomSheetMenuType)object0), "type");
                Article article0 = cafeArticleViewFragment0.o().getArticle();
                Section section0 = Section.Companion.getSectionByBoard((article0 == null ? null : article0.getBoard()));
                Layer layer0 = ((ArticleBottomSheetMenuType)object0).getLayer(cafeArticleViewFragment0.o().isNightMode());
                t.click$default(section0, Page.article_view_tab, layer0, null, null, null, 56, null);
                j j0 = j.Companion.newInstance(((ArticleBottomSheetMenuType)object0));
                O o5 = cafeArticleViewFragment0.requireActivity();
                A.checkNotNullExpressionValue(o5, "requireActivity(...)");
                j0.doAction(o5, cafeArticleViewFragment0.o().getArticle(), cafeArticleViewFragment0.E);
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNull(((Comment)object0));
                a a1 = (a)cafeArticleViewFragment0.w.getValue();
                A.checkNotNull(a1, "null cannot be cast to non-null type net.daum.android.cafe.activity.articleview.article.common.view.ContentViewController");
                ((n)a1).highlightComment(((Comment)object0).seq);
                return L.INSTANCE;
            }
            case 4: {
                if(((String)object0) != null) {
                    cafeArticleViewFragment0.handleGetPhoto(((String)object0));
                    return L.INSTANCE;
                }
                cafeArticleViewFragment0.cancelGetPhoto();
                return L.INSTANCE;
            }
            case 5: {
                Void void0 = (Void)object0;
                cafeArticleViewFragment0.loadArticle();
                return L.INSTANCE;
            }
            case 6: {
                Void void1 = (Void)object0;
                cafeArticleViewFragment0.o().loadComments();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((od.l)object0), "action");
                if(((od.l)object0) instanceof i) {
                    Board board0 = cafeArticleViewFragment0.n();
                    t.click$default(Section.Companion.getSectionByBoard(board0), Page.article_view_tab, Layer.quickmenu_btn, null, null, null, 56, null);
                    return L.INSTANCE;
                }
                if(((od.l)object0) instanceof f) {
                    Board board1 = cafeArticleViewFragment0.n();
                    t.click$default(Section.Companion.getSectionByBoard(board1), Page.article_view_tab, Layer.comment_write_btn_2, null, null, null, 56, null);
                    g g0 = new g();
                    O o0 = cafeArticleViewFragment0.requireActivity();
                    A.checkNotNullExpressionValue(o0, "requireActivity(...)");
                    g0.doAction(o0, cafeArticleViewFragment0.o().getArticle(), cafeArticleViewFragment0.E);
                    return L.INSTANCE;
                }
                if(((od.l)object0) instanceof e) {
                    Board board2 = cafeArticleViewFragment0.n();
                    t.click$default(Section.Companion.getSectionByBoard(board2), Page.article_view_tab, Layer.comment_view_btn_6, null, null, null, 56, null);
                    S8.a a0 = new S8.a();
                    O o1 = cafeArticleViewFragment0.requireActivity();
                    A.checkNotNullExpressionValue(o1, "requireActivity(...)");
                    a0.doAction(o1, cafeArticleViewFragment0.o().getArticle(), cafeArticleViewFragment0.E);
                    return L.INSTANCE;
                }
                if(((od.l)object0) instanceof od.j) {
                    Board board3 = cafeArticleViewFragment0.n();
                    t.click$default(Section.Companion.getSectionByBoard(board3), Page.article_view_tab, Layer.article_share_btn, null, null, null, 56, null);
                    S8.e e0 = new S8.e();
                    O o2 = cafeArticleViewFragment0.requireActivity();
                    A.checkNotNullExpressionValue(o2, "requireActivity(...)");
                    e0.doAction(o2, cafeArticleViewFragment0.o().getArticle(), cafeArticleViewFragment0.E);
                    return L.INSTANCE;
                }
                if(((od.l)object0) instanceof od.g) {
                    Board board4 = cafeArticleViewFragment0.n();
                    t.click$default(Section.Companion.getSectionByBoard(board4), Page.article_view_tab, Layer.urlcopy_btn, null, null, null, 56, null);
                    b b0 = new b();
                    O o3 = cafeArticleViewFragment0.requireActivity();
                    A.checkNotNullExpressionValue(o3, "requireActivity(...)");
                    b0.doAction(o3, cafeArticleViewFragment0.o().getArticle(), cafeArticleViewFragment0.E);
                    return L.INSTANCE;
                }
                if(((od.l)object0) instanceof h) {
                    Board board5 = cafeArticleViewFragment0.n();
                    t.click$default(Section.Companion.getSectionByBoard(board5), Page.article_view_tab, Layer.article_more_btn, null, null, null, 56, null);
                    S8.c c0 = new S8.c();
                    O o4 = cafeArticleViewFragment0.requireActivity();
                    A.checkNotNullExpressionValue(o4, "requireActivity(...)");
                    c0.doAction(o4, cafeArticleViewFragment0.o().getArticle(), cafeArticleViewFragment0.E);
                }
                return L.INSTANCE;
            }
        }
    }
}

