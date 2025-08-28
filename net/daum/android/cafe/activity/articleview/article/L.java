package net.daum.android.cafe.activity.articleview.article;

import Bc.b;
import W8.a;
import android.content.Context;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.m;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.util.setting.SettingManager;

public final class l extends a {
    public final ArticleViewFragment a;

    public l(ArticleViewFragment articleViewFragment0) {
        this.a = articleViewFragment0;
        super();
    }

    @Override  // W8.a
    public void downloadAddfile(String s) {
        A.checkNotNullParameter(s, "addfileUrl");
        this.a.n().downloadAddFile(s);
    }

    @Override  // W8.a
    public void initParamFromScrap(String s) {
        A.checkNotNullParameter(s, "scrapUrl");
        CafeBaseFragment.clickCode$default(this.a, Layer.scrap, null, null, null, 14, null);
        ArticleViewFragment.access$getArticleViewHelper(this.a).initParamFromScrap(s);
    }

    @Override  // W8.a
    public void loadArticleImageList(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        CafeBaseFragment.clickCode$default(this.a, Layer.image, null, null, null, 14, null);
        this.a.n().loadArticleImageList(s);
    }

    @Override  // W8.a
    public void loadArticleSendUrl(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        this.a.n().loadArticleBeforePush(articleMeta0);
    }

    @Override  // W8.a
    public void loadCategoryRecommend(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        CafeBaseFragment.clickCode$default(this.a, Layer.category_post, null, null, null, 14, null);
        this.a.n().loadArticleBeforePush(articleMeta0);
    }

    @Override  // W8.a
    public void loadCommentImageList(String s) {
        A.checkNotNullParameter(s, "commentSeq");
        this.a.n().loadCommentImageList(s);
    }

    @Override  // W8.a
    public void loadNextArticle() {
        this.a.n().loadArticleAt(2);
    }

    @Override  // W8.a
    public void loadPopularOther(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        CafeBaseFragment.clickCode$default(this.a, Layer.more_article_title_2, null, null, null, 14, null);
        this.a.n().loadArticleBeforePush(articleMeta0);
    }

    @Override  // W8.a
    public void loadPopularRecommend(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        CafeBaseFragment.clickCode$default(this.a, Layer.recommend_article_title, null, null, null, 14, null);
        this.a.n().loadArticleBeforePush(articleMeta0);
    }

    @Override  // W8.a
    public void loadPrevArticle() {
        this.a.n().loadArticleAt(0);
    }

    @Override  // W8.a
    public void lockScrollPager(boolean z) {
        if(SettingManager.isSlideArticleSetting()) {
            ArticleViewFragment.access$getBinding(this.a).viewPager.setEnablePager(!z);
            this.a.o().setStateEnablePager(!z);
        }
    }

    @Override  // W8.a
    public void loginAndRefresh() {
        O o0 = this.a.requireActivity();
        d d0 = new d(this.a, 3);
        LoginFacade.startLogin$default(LoginFacade.INSTANCE, o0, d0, null, 4, null);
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
    public void openBoard() {
        this.a.n().openBoard();
    }

    @Override  // W8.a
    public void openCafe(String s) {
        A.checkNotNullParameter(s, "grpcode");
        CafeBaseFragment.clickCode$default(this.a, Layer.cafe_visit_btn, null, null, null, 14, null);
        Context context0 = this.a.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        CafeActivity.Companion.intent(context0).grpCode(s).startFragment(CafeFragmentType.CAFE_HOME).start();
    }

    @Override  // W8.a
    public void openCommentMenu(String s) {
        A.checkNotNullParameter(s, "commentSeq");
        this.a.n().openCommentMenu(s);
    }

    @Override  // W8.a
    public void openCommentProfile(String s) {
        A.checkNotNullParameter(s, "commentSeq");
        this.a.n().openCommentProfile(s);
    }

    @Override  // W8.a
    public void openCommentsActivity() {
        CafeBaseFragment.clickCode$default(this.a, Layer.comment_view_btn, null, null, null, 14, null);
        this.a.n().openCommentsActivity();
    }

    @Override  // W8.a
    public void openDaumMapApp(String s) {
        A.checkNotNullParameter(s, "url");
        ArticleViewFragment.access$getArticleViewHelper(this.a).openDaumMapApp(s);
    }

    @Override  // W8.a
    public void openKakaotalkEmoticonStore(String s) {
        A.checkNotNullParameter(s, "url");
        b.checkThenStartScheme(s);
    }

    @Override  // W8.a
    public void openSearchArticle(ArticleMeta articleMeta0) {
        CafeBaseFragment.clickCode$default(this.a, Layer.more_search_article, null, null, null, 14, null);
        if(articleMeta0 == null) {
            return;
        }
        this.a.n().loadArticleBeforePush(articleMeta0);
    }

    @Override  // W8.a
    public void openWriterProfile() {
        this.a.n().openWriterProfile();
    }

    @Override  // W8.a
    public void sendReport() {
        this.a.n().sendReport();
    }

    @Override  // W8.a
    public void showCommentWriteForm() {
        CafeBaseFragment.clickCode$default(this.a, Layer.comment_write_btn, null, null, null, 14, null);
        this.a.n().showCommentWriteForm();
    }

    @Override  // W8.a
    public void trackTiara(m m0) {
        A.checkNotNullParameter(m0, "tiaraEvent");
        m0.track(this.a.i());
    }
}

