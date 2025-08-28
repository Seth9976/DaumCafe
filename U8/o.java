package U8;

import E9.f;
import L1.a;
import N8.l;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.article.ArticleData;
import net.daum.android.cafe.model.article.ArticlePageInfo;

public final class o extends a implements n {
    public static final int $stable = 8;
    public final Context d;
    public final X8.a e;
    public final U7.a f;
    public l g;
    public ArticleData h;
    public int i;
    public boolean j;

    public o(Context context0, X8.a a0, U7.a a1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "articleViewHelper");
        A.checkNotNullParameter(a1, "onRefresh");
        super();
        this.d = context0;
        this.e = a0;
        this.f = a1;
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
            l l0 = this.g;
            if(l0 != null) {
                l0.clearContentView();
            }
        }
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
        return this.j ? -2 : super.getItemPosition(object0);
    }

    @Override  // U8.n
    public WebView getWebView() {
        return null;
    }

    @Override  // U8.n
    public void highlightComment(int v) {
        l l0 = this.g;
        if(l0 != null) {
            l0.highlightComment(v);
        }
    }

    @Override  // L1.a
    public Object instantiateItem(ViewGroup viewGroup0, int v) {
        l l0;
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
        Context context0 = this.d;
        if(!z) {
            l0 = new l(context0, this.e);
            l0.setOnRefreshListener(new f(this, 10));
            viewGroup0.addView(l0);
            this.g = l0;
            return l0;
        }
        l0 = new FrameLayout(context0);
        viewGroup0.addView(l0, new ViewGroup.LayoutParams(-1, -1));
        return l0;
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
        Comments comments0 = articleData0.getMemoComments();
        l l0 = this.g;
        if(l0 != null) {
            A.checkNotNull(comments0);
            l0.render(comments0.article, comments0, v);
        }
        l l1 = this.g;
        if(l1 != null) {
            l1.endLoading();
        }
    }

    @Override  // U8.n
    public void renderComments(ArticleData articleData0, int v) {
        A.checkNotNullParameter(articleData0, "articleData");
        l l0 = this.g;
        if(l0 != null) {
            Comments comments0 = articleData0.getMemoComments();
            A.checkNotNullExpressionValue(comments0, "getMemoComments(...)");
            l0.renderComments(comments0, v);
        }
    }

    @Override  // U8.n
    public void setData(ArticleData articleData0) {
        A.checkNotNullParameter(articleData0, "articleData");
        this.h = articleData0;
        int v = articleData0.getArticlePageInfo().getCount();
        this.j = this.i != v;
        this.i = v;
        this.notifyDataSetChanged();
    }

    @Override  // U8.n
    public void updateInterestArticleState(String s) {
        A.checkNotNullParameter(s, "turn");
        l l0 = this.g;
        if(l0 != null) {
            l0.newCommentAlarmButtonSelect(s);
        }
    }

    @Override  // U8.n
    public void updateViewMode(boolean z) {
    }
}

