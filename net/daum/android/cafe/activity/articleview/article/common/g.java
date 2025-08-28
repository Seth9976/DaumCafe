package net.daum.android.cafe.activity.articleview.article.common;

import Bc.b;
import Bd.c;
import Q8.q;
import U8.f;
import W8.a;
import android.content.Context;
import androidx.fragment.app.O;
import com.kakao.emoticon.model.EmoticonViewParam;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.l0;
import net.daum.android.cafe.activity.profile.ProfileActivity;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.m;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.external.tiara.u;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.util.setting.SettingManager;

public final class g extends a {
    public final CafeArticleViewFragment a;

    public g(CafeArticleViewFragment cafeArticleViewFragment0) {
        this.a = cafeArticleViewFragment0;
        super();
    }

    public final void a() {
        CafeArticleViewFragment.access$getContentViewController(this.a).clearContentView(-1);
    }

    @Override  // W8.a
    public void downloadAddfile(String s) {
        A.checkNotNullParameter(s, "addfileUrl");
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        O o0 = cafeArticleViewFragment0.getActivity();
        if(o0 instanceof CafeActivity) {
            ((CafeActivity)o0).downloadAddfile(cafeArticleViewFragment0.o().getArticle(), s);
        }
    }

    @Override  // W8.a
    public void foldKeyboard() {
        c c0 = this.a.y;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
            c0 = null;
        }
        c0.fold();
    }

    @Override  // W8.a
    public void initParamFromScrap(String s) {
        A.checkNotNullParameter(s, "scrapUrl");
        Article article0 = this.a.o().getArticle();
        t.click$default(Section.Companion.getSectionByBoard((article0 == null ? null : article0.getBoard())), Page.article_view, Layer.scrap, null, null, null, 56, null);
        CafeArticleViewFragment.access$getArticleViewHelper(this.a).initParamFromScrap(s);
    }

    @Override  // W8.a
    public void loadArticleImageList(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Article article0 = cafeArticleViewFragment0.o().getArticle();
        if(article0 == null) {
            return;
        }
        u.click(article0.getBoard(), Page.article_view, Layer.image_2);
        CafeArticleViewFragment.access$sendImageSizeLog(cafeArticleViewFragment0, article0);
        CafeArticleViewFragment.access$getArticleViewHelper(cafeArticleViewFragment0).loadImageList(s, article0.getImageList(), article0);
    }

    @Override  // W8.a
    public void loadArticleSendUrl(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        this.a();
        this.a.resetWhenPageChange();
        this.a.o().loadArticle(articleMeta0);
    }

    @Override  // W8.a
    public void loadCategoryRecommend(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        Article article0 = this.a.o().getArticle();
        t.click$default(Section.Companion.getSectionByBoard((article0 == null ? null : article0.getBoard())), Page.article_view, Layer.category_post, null, null, null, 56, null);
        this.a();
        this.a.resetWhenPageChange();
        this.a.o().loadArticle(articleMeta0);
    }

    @Override  // W8.a
    public void loadCommentImageList(String s) {
        A.checkNotNullParameter(s, "commentSeq");
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Article article0 = cafeArticleViewFragment0.o().getArticle();
        if(article0 == null) {
            return;
        }
        u.click(article0.getBoard(), Page.article_view, Layer.comment_image_2);
        Comment comment0 = cafeArticleViewFragment0.o().getComment(s);
        if(comment0 != null) {
            if(comment0.hasMovie()) {
                CafeArticleViewFragment.access$getArticleViewHelper(cafeArticleViewFragment0).clickMovieImage(comment0);
                return;
            }
            Iterable iterable0 = cafeArticleViewFragment0.o().getCommentList();
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: iterable0) {
                if(!((Comment)object0).isBlocked(article0.isAnonymousBoard())) {
                    arrayList0.add(object0);
                }
            }
            CafeArticleViewFragment.access$getArticleViewHelper(cafeArticleViewFragment0).goCommentImageViewer(arrayList0, comment0, article0, true);
        }
    }

    @Override  // W8.a
    public void loadNextArticle() {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Article article0 = cafeArticleViewFragment0.o().getArticle();
        if(article0 == null) {
            return;
        }
        u.click(article0.getBoard(), Page.article_view, Layer.more_article_title);
        this.a();
        cafeArticleViewFragment0.resetWhenPageChange();
        int v = cafeArticleViewFragment0.o().getArticlePageInfo().getStartPage();
        cafeArticleViewFragment0.o().loadArticleAt(v + 1);
    }

    @Override  // W8.a
    public void loadPopularOther(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        this.a();
        this.a.resetWhenPageChange();
        this.a.o().loadArticle(articleMeta0);
    }

    @Override  // W8.a
    public void loadPopularRecommend(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        t.click$default(Section.top, Page.hot_article_view, Layer.recommend_article_title, null, null, null, 56, null);
        this.a();
        this.a.resetWhenPageChange();
        this.a.o().loadArticle(articleMeta0);
    }

    @Override  // W8.a
    public void loadPrevArticle() {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Article article0 = cafeArticleViewFragment0.o().getArticle();
        if(article0 == null) {
            return;
        }
        u.click(article0.getBoard(), Page.article_view, Layer.more_article_title);
        this.a();
        cafeArticleViewFragment0.resetWhenPageChange();
        int v = cafeArticleViewFragment0.o().getArticlePageInfo().getStartPage();
        cafeArticleViewFragment0.o().loadArticleAt(v - 1);
    }

    @Override  // W8.a
    public void lockScrollPager(boolean z) {
        if(SettingManager.isSlideArticleSetting()) {
            CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
            CafeArticleViewFragment.access$getBinding(cafeArticleViewFragment0).viewPager.setEnablePager(!z);
            if(CafeArticleViewFragment.access$getViewPagerAdapter(cafeArticleViewFragment0) instanceof f) {
                L1.a a0 = CafeArticleViewFragment.access$getViewPagerAdapter(cafeArticleViewFragment0);
                A.checkNotNull(a0, "null cannot be cast to non-null type net.daum.android.cafe.activity.articleview.article.common.view.CafeArticleViewPagerAdapter");
                ((f)a0).setStateEnablePager(!z);
            }
        }
    }

    @Override  // W8.a
    public void loginAndRefresh() {
        O o0 = this.a.getActivity();
        d d0 = new d(this.a, 6);
        LoginFacade.startLogin$default(LoginFacade.INSTANCE, o0, null, d0, 2, null);
    }

    @Override  // W8.a
    public void onTvpotVideoPlay(String s) {
        A.checkNotNullParameter(s, "data");
        net.daum.android.cafe.activity.video.a.play(this.a.getContext(), "MD", s);
    }

    @Override  // W8.a
    public void onYoutubeVideoPlay(String s) {
        A.checkNotNullParameter(s, "data");
        net.daum.android.cafe.activity.video.a.play(this.a.getContext(), "MY", s);
    }

    @Override  // W8.a
    public void openAddFileView() {
        Article article0 = this.a.o().getArticle();
        t.click$default(Section.Companion.getSectionByBoard((article0 == null ? null : article0.getBoard())), Page.article_view, Layer.attachfile_btn, null, null, null, 56, null);
        CafeArticleViewFragment.access$getArticleViewHelper(this.a).goAddFile(this.a.o().getArticle());
    }

    @Override  // W8.a
    public void openBoard() {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Article article0 = cafeArticleViewFragment0.o().getArticle();
        if(article0 == null) {
            return;
        }
        cafeArticleViewFragment0.m().cafeGoAction(new l0(article0.getFldid()));
    }

    @Override  // W8.a
    public void openCafe(String s) {
        A.checkNotNullParameter(s, "grpcode");
        Context context0 = this.a.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        CafeActivity.Companion.intent(context0).flags(0x24000000).grpCode(s).start();
    }

    @Override  // W8.a
    public void openCommentMenu(String s) {
        A.checkNotNullParameter(s, "commentSeq");
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Article article0 = cafeArticleViewFragment0.o().getArticle();
        t.click$default(Section.Companion.getSectionByBoard((article0 == null ? null : article0.getBoard())), Page.article_view, Layer.comment_more_btn, null, null, null, 56, null);
        Comment comment0 = cafeArticleViewFragment0.o().getComment(s);
        if(comment0 != null) {
            CafeArticleViewFragment.access$commentsMenuClick(cafeArticleViewFragment0, comment0);
        }
    }

    @Override  // W8.a
    public void openCommentProfile(String s) {
        A.checkNotNullParameter(s, "commentSeq");
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Context context0 = cafeArticleViewFragment0.getContext();
        if(context0 == null) {
            return;
        }
        Article article0 = cafeArticleViewFragment0.o().getArticle();
        if(article0 == null) {
            return;
        }
        Comment comment0 = cafeArticleViewFragment0.o().getComment(s);
        if(comment0 == null) {
            return;
        }
        if(!comment0.getNickcover() && (comment0.userid != null && comment0.userid.length() != 0)) {
            ProfileActivity.Companion.intent(context0).grpcode(article0.getGrpcode()).datetime(comment0.regDateTime).userid((comment0.userid == null ? "" : comment0.userid)).startForResult(RequestCode.PROFILE_ACTIVITY.getCode());
        }
    }

    @Override  // W8.a
    public void openCommentsActivity() {
        Article article0 = this.a.o().getArticle();
        u.click((article0 == null ? null : article0.getBoard()), Page.article_view, Layer.comment_view_btn_4);
        this.a.showCommentsView();
    }

    @Override  // W8.a
    public void openDaumMapApp(String s) {
        A.checkNotNullParameter(s, "url");
        CafeArticleViewFragment.access$getArticleViewHelper(this.a).openDaumMapApp(s);
    }

    @Override  // W8.a
    public void openKakaotalkEmoticonStore(String s) {
        A.checkNotNullParameter(s, "url");
        b.checkThenStartScheme(s);
    }

    @Override  // W8.a
    public void openWriterProfile() {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Article article0 = cafeArticleViewFragment0.o().getArticle();
        if(article0 == null) {
            return;
        }
        if(article0.getUserid().length() == 0) {
            return;
        }
        u.click(article0.getBoard(), Page.article_view, Layer.member_profile);
        Context context0 = cafeArticleViewFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        ProfileActivity.Companion.intent(context0).grpcode(article0.getGrpcode()).userid(article0.getUserid()).datetimeFrom(article0.getRegDttm()).startForResult(RequestCode.PROFILE_ACTIVITY.getCode());
    }

    @Override  // W8.a
    public void refreshComments() {
        Article article0 = this.a.o().getArticle();
        t.click$default(Section.Companion.getSectionByBoard((article0 == null ? null : article0.getBoard())), Page.article_view, Layer.refresh_btn, null, null, null, 56, null);
        this.a.o().refreshComments();
    }

    @Override  // W8.a
    public void sendReport() {
        q q0 = new q();
        O o0 = this.a.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        q0.doAction(o0, this.a.o().getArticle(), null);
    }

    @Override  // W8.a
    public void setCommentNoti(String s) {
        A.checkNotNullParameter(s, "currentState");
        Article article0 = this.a.o().getArticle();
        t.click$default(Section.Companion.getSectionByBoard((article0 == null ? null : article0.getBoard())), Page.article_view, Layer.comment_noti_btn, null, null, null, 56, null);
        this.a.o().switchInterestArticle((A.areEqual("ON", s) ? "OFF" : "ON"));
    }

    @Override  // W8.a
    public void showCommentWriteForm() {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Article article0 = cafeArticleViewFragment0.o().getArticle();
        if(article0 == null) {
            return;
        }
        u.click(article0.getBoard(), Page.article_view, Layer.comment_write_btn);
        S8.g g0 = new S8.g();
        O o0 = cafeArticleViewFragment0.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        g0.doAction(o0, article0, cafeArticleViewFragment0.E);
    }

    @Override  // W8.a
    public void showEmoticonInfo(EmoticonViewParam emoticonViewParam0) {
        A.checkNotNullParameter(emoticonViewParam0, "param");
        O o0 = this.a.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        V9.a.INSTANCE.showEmoticonInfoDialog(o0, emoticonViewParam0);
    }

    @Override  // W8.a
    public void trackTiara(m m0) {
        A.checkNotNullParameter(m0, "tiaraEvent");
        Board board0 = this.a.n();
        m0.track(Section.Companion.getSectionByBoard(board0), Page.article_view);
    }

    @Override  // W8.a
    public void unblockUser(String s) {
        A.checkNotNullParameter(s, "commentSeq");
        Context context0 = this.a.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        sc.c.showUnblockDialog(context0, new com.kakao.keditor.widget.extention.a(12, this.a, s));
    }
}

