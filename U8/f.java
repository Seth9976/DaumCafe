package U8;

import Aa.b;
import L1.a;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.compose.animation.j0;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import kotlin.l;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.article.ArticleData;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.model.article.ArticlePageInfo;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.CafeSwipeRefreshLayout;

public final class f extends a implements n {
    public static final int $stable = 8;
    public final Context d;
    public final U7.a e;
    public final l f;
    public final l g;
    public ArticleData h;
    public boolean i;
    public boolean j;
    public boolean k;

    public f(Context context0, X8.a a0, U7.a a1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "articleViewHelper");
        A.checkNotNullParameter(a1, "onRefresh");
        super();
        this.d = context0;
        this.e = a1;
        this.f = kotlin.n.lazy(new b(13, this, a0));
        this.g = kotlin.n.lazy(new E9.f(this, 9));
    }

    @Override  // U8.n
    public void clearContentView(int v) {
        ArticleData articleData0 = this.h;
        boolean z = false;
        if(articleData0 != null) {
            ArticlePageInfo articlePageInfo0 = articleData0.getArticlePageInfo();
            if(articlePageInfo0 != null && articlePageInfo0.getStartPage() == v) {
                z = true;
            }
        }
        if(!z) {
            this.d().pauseWebView();
        }
    }

    public final j d() {
        return (j)this.f.getValue();
    }

    @Override  // L1.a
    public void destroyItem(ViewGroup viewGroup0, int v, Object object0) {
        A.checkNotNullParameter(viewGroup0, "container");
        A.checkNotNullParameter(object0, "object");
        viewGroup0.removeView(((View)object0));
    }

    @Override  // L1.a
    public int getCount() {
        ArticleData articleData0 = this.h;
        if(articleData0 != null) {
            ArticlePageInfo articlePageInfo0 = articleData0.getArticlePageInfo();
            return articlePageInfo0 == null ? 0 : articlePageInfo0.getCount();
        }
        return 0;
    }

    @Override  // L1.a
    public int getItemPosition(Object object0) {
        A.checkNotNullParameter(object0, "object");
        return this.k ? -2 : super.getItemPosition(object0);
    }

    @Override  // U8.n
    public WebView getWebView() {
        return this.d().getWebView();
    }

    @Override  // U8.n
    public void highlightComment(int v) {
        j j0 = this.d();
        String s = String.format("commentRenderer.scrollTo(%d, true);", Arrays.copyOf(new Object[]{v}, 1));
        A.checkNotNullExpressionValue(s, "format(...)");
        j0.loadCommentScript(s);
    }

    @Override  // L1.a
    public Object instantiateItem(ViewGroup viewGroup0, int v) {
        boolean z;
        A.checkNotNullParameter(viewGroup0, "container");
        ArticleData articleData0 = this.h;
        if(articleData0 == null) {
            z = true;
        }
        else {
            ArticlePageInfo articlePageInfo0 = articleData0.getArticlePageInfo();
            z = articlePageInfo0 == null ? true : articlePageInfo0.isNoContentPage(v);
        }
        if(!z) {
            l l0 = this.g;
            if(viewGroup0 != ((CafeSwipeRefreshLayout)l0.getValue()).getParent()) {
                viewGroup0.addView(((CafeSwipeRefreshLayout)l0.getValue()), new ViewGroup.LayoutParams(-1, -1));
            }
            return (CafeSwipeRefreshLayout)l0.getValue();
        }
        FrameLayout frameLayout0 = new FrameLayout(this.d);
        viewGroup0.addView(frameLayout0, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout0;
    }

    @Override  // L1.a
    public boolean isViewFromObject(View view0, Object object0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(object0, "object");
        return view0 == object0;
    }

    @Override  // U8.n
    public void render(ArticleData articleData0, boolean z, int v) {
        A.checkNotNullParameter(articleData0, "articleData");
        this.d().resumeWebView();
        ((CafeSwipeRefreshLayout)this.g.getValue()).setProgressBackgroundColorBy(z);
        Article article0 = articleData0.getArticle();
        Section section0 = Section.Companion.getSectionByBoard((article0 == null ? null : article0.getBoard()));
        this.d().setTiaraSection(new net.daum.android.cafe.external.tiara.n(section0, Page.article_view, null, false, false, 28, null));
        j j0 = this.d();
        ArticleMeta articleMeta0 = articleData0.getArticlePageInfo().getCurrentArticleMeta();
        A.checkNotNullExpressionValue(articleMeta0, "getCurrentArticleMeta(...)");
        String s = net.daum.android.cafe.dao.base.a.INSTANCE.getCafeBaseUrl(articleMeta0);
        String s1 = articleData0.getHtmlArticleContent();
        A.checkNotNullExpressionValue(s1, "getHtmlArticleContent(...)");
        j0.loadDataWithBaseURL(s, s1, "text/html", "UTF-8");
        ((CafeSwipeRefreshLayout)this.g.getValue()).setRefreshing(false);
    }

    @Override  // U8.n
    public void renderComments(ArticleData articleData0, int v) {
        A.checkNotNullParameter(articleData0, "articleData");
        String s = articleData0.getCommentDataString();
        if(z.isEmpty(s)) {
            return;
        }
        String s1 = j0.n(2, "commentRenderer.commentReRender(%s, %d);", "format(...)", new Object[]{s, v});
        this.d().loadCommentScript(s1);
    }

    @Override  // U8.n
    public void setData(ArticleData articleData0) {
        A.checkNotNullParameter(articleData0, "articleData");
        this.h = articleData0;
        ArticlePageInfo articlePageInfo0 = articleData0.getArticlePageInfo();
        this.k = this.i != articlePageInfo0.getHasPrevArticle() || this.j != articlePageInfo0.getHasNextArticle();
        this.i = articlePageInfo0.getHasPrevArticle();
        this.j = articlePageInfo0.getHasNextArticle();
        this.notifyDataSetChanged();
    }

    public final void setStateEnablePager(boolean z) {
        this.d().setEnablePager(z);
    }

    @Override  // U8.n
    public void updateInterestArticleState(String s) {
        A.checkNotNullParameter(s, "turn");
        j j0 = this.d();
        String s1 = String.format("javascript:pushSetting(\"%s\");", Arrays.copyOf(new Object[]{s}, 1));
        A.checkNotNullExpressionValue(s1, "format(...)");
        j0.updateInterestArticleScript(s1);
    }

    @Override  // U8.n
    public void updateViewMode(boolean z) {
        ((CafeSwipeRefreshLayout)this.g.getValue()).setProgressBackgroundColorBy(z);
        j j0 = this.d();
        String s = String.format("contentSetter.changeView(\"%s\");", Arrays.copyOf(new Object[]{(z ? "dark" : "light")}, 1));
        A.checkNotNullExpressionValue(s, "format(...)");
        j0.updateViewModeScript(s);
    }
}

