package net.daum.android.cafe.activity.articleview.article;

import O7.d;
import U7.p;
import U8.c;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.article.ArticleData;
import net.daum.android.cafe.model.article.ArticleMeta;

@d(c = "net.daum.android.cafe.activity.articleview.article.ArticleViewFragment$observeViewModel$3", f = "ArticleViewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/articleview/article/ArticleViewUiEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ArticleViewFragment.observeViewModel.3 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public ArticleViewFragment.observeViewModel.3(ArticleViewFragment articleViewFragment0, kotlin.coroutines.d d0) {
        ArticleViewFragment.this = articleViewFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new ArticleViewFragment.observeViewModel.3(ArticleViewFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((g0)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(g0 g00, kotlin.coroutines.d d0) {
        return ((ArticleViewFragment.observeViewModel.3)this.create(g00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        g0 g00 = (g0)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(g00 instanceof X) {
            ArticleViewUiState articleViewUiState0 = ((X)g00).getUiState();
            boolean z = ((X)g00).isClearWebView();
            ArticleViewFragment.access$showArticle(ArticleViewFragment.this, articleViewUiState0, z);
            return L.INSTANCE;
        }
        if(g00 instanceof d0) {
            ArticleViewFragment.access$getViewPagerAdapter(ArticleViewFragment.this).renderComments(((d0)g00).getArticleData(), ((d0)g00).getInsertSeq());
            return L.INSTANCE;
        }
        if(g00 instanceof e0) {
            ArticleViewFragment.access$getViewPagerAdapter(ArticleViewFragment.this).updateViewMode(((e0)g00).isNightMode());
            return L.INSTANCE;
        }
        if(g00 instanceof Z) {
            ArticleMeta articleMeta0 = ((Z)g00).getArticleMeta();
            ArticleViewFragment.access$showCommentsView(ArticleViewFragment.this, articleMeta0);
            return L.INSTANCE;
        }
        if(g00 instanceof Y) {
            ArticleData articleData0 = ((Y)g00).getArticleData();
            ArticleViewFragment.access$showCommentWriteForm(ArticleViewFragment.this, articleData0);
            return L.INSTANCE;
        }
        if(g00 instanceof V) {
            Article article0 = ((V)g00).getArticle();
            ArticleViewFragment.access$openWriterProfile(ArticleViewFragment.this, article0);
            return L.INSTANCE;
        }
        if(g00 instanceof U) {
            Article article1 = ((U)g00).getArticle();
            Comment comment0 = ((U)g00).getComment();
            ArticleViewFragment.access$openCommentProfile(ArticleViewFragment.this, article1, comment0);
            return L.INSTANCE;
        }
        if(g00 instanceof S) {
            Article article2 = ((S)g00).getArticle();
            ArticleViewFragment.access$openBoard(ArticleViewFragment.this, article2);
            return L.INSTANCE;
        }
        if(g00 instanceof N) {
            String s = ((N)g00).getImageUrl();
            Article article3 = ((N)g00).getArticle();
            ArticleViewFragment.access$loadArticleImageList(ArticleViewFragment.this, s, article3);
            return L.INSTANCE;
        }
        if(g00 instanceof O) {
            Article article4 = ((O)g00).getArticle();
            Comment comment1 = ((O)g00).getComment();
            List list0 = ((O)g00).getCommentList();
            ArticleViewFragment.access$loadCommentImageList(ArticleViewFragment.this, article4, comment1, list0);
            return L.INSTANCE;
        }
        if(g00 instanceof T) {
            ArticleViewType articleViewType0 = ((T)g00).getViewType();
            Article article5 = ((T)g00).getArticle();
            Comment comment2 = ((T)g00).getComment();
            ArticleViewFragment.access$commentsMenuClick(ArticleViewFragment.this, articleViewType0, article5, comment2);
            return L.INSTANCE;
        }
        if(g00 instanceof M) {
            Article article6 = ((M)g00).getArticle();
            String s1 = ((M)g00).getAddFileUrl();
            ArticleViewFragment.access$downloadAddFile(ArticleViewFragment.this, article6, s1);
            return L.INSTANCE;
        }
        if(g00 instanceof W) {
            Article article7 = ((W)g00).getArticle();
            ArticleViewFragment.access$sendReport(ArticleViewFragment.this, article7);
            return L.INSTANCE;
        }
        if(g00 instanceof c0) {
            Article article8 = ((c0)g00).getArticle();
            boolean z1 = ((c0)g00).isBookmarked();
            ArticleViewFragment.access$toggleBookmark(ArticleViewFragment.this, article8, z1);
            return L.INSTANCE;
        }
        if(g00 instanceof f0) {
            Article article9 = ((f0)g00).getArticle();
            ArticleViewFragment.access$visitCafe(ArticleViewFragment.this, article9);
            return L.INSTANCE;
        }
        if(g00 instanceof b0) {
            ArticleMeta articleMeta1 = ((b0)g00).getArticleMeta();
            ArticleViewType articleViewType1 = ((b0)g00).getViewType();
            Article article10 = ((b0)g00).getArticle();
            ArticleViewFragment.access$showShareDialog(ArticleViewFragment.this, articleMeta1, articleViewType1, article10);
            return L.INSTANCE;
        }
        if(g00 instanceof a0) {
            ArticleViewType articleViewType2 = ((a0)g00).getViewType();
            Article article11 = ((a0)g00).getArticle();
            boolean z2 = ((a0)g00).isNightMode();
            ArticleViewFragment.access$showMoreDialog(ArticleViewFragment.this, articleViewType2, article11, z2);
            return L.INSTANCE;
        }
        if(g00 instanceof P) {
            ArticleViewFragment.access$onForceBackPressed(ArticleViewFragment.this);
            return L.INSTANCE;
        }
        if(!(g00 instanceof Q)) {
            throw new NoWhenBranchMatchedException();
        }
        androidx.fragment.app.O o0 = ArticleViewFragment.this.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        c.Companion.getInstance(o0).download(ArticleViewFragment.access$getViewPagerAdapter(ArticleViewFragment.this).getWebView(), ((Q)g00).isCopy());
        return L.INSTANCE;
    }
}

