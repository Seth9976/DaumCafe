package F9;

import Ld.b;
import Ld.d;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.cafe.search.content.list.SearchType;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;
import wd.f;

public final class l extends b {
    public static final int $stable;
    public static final j Companion;
    public f b;
    public f c;
    public q9.b d;
    public ArrayList e;
    public boolean f;
    public boolean g;
    public SearchType h;
    public String i;
    public int j;
    public boolean k;

    static {
        l.Companion = new j(null);
        l.$stable = 8;
    }

    public l() {
        this(null, null, null, 7, null);
    }

    public l(f f0, f f1, q9.b b0) {
        super();
        this.b = f0;
        this.c = f1;
        this.d = b0;
        this.e = new ArrayList();
        this.h = SearchType.BOARD_ARTICLE;
        this.i = "";
    }

    public l(f f0, f f1, q9.b b0, int v, s s0) {
        if((v & 1) != 0) {
            f0 = null;
        }
        if((v & 2) != 0) {
            f1 = null;
        }
        if((v & 4) != 0) {
            b0 = null;
        }
        this(f0, f1, b0);
    }

    public final void a(List list0) {
        boolean z = false;
        if(!this.h.isNormalBoard()) {
            if(!list0.isEmpty()) {
                z = true;
            }
        }
        else if(this.e.size() < this.j) {
            z = true;
        }
        this.g = z;
    }

    public final void addData(List list0) {
        A.checkNotNullParameter(list0, "articleList");
        this.e.addAll(list0);
        this.a(list0);
        q9.b b0 = this.d;
        if(b0 != null) {
            b0.stateNoMoreLoading(this.g);
        }
        this.notifyDataSetChanged();
    }

    @Override  // Ld.b
    public void bindHolder(Object object0, int v) {
        A.checkNotNullParameter(((z1)object0), "holder");
        if(((z1)object0) instanceof a) {
            Article article0 = this.getItem(v);
            if(article0 != null) {
                ((a)(((z1)object0))).bind(article0, this.i, this.k, new i(this, v, 0));
            }
        }
        else if(((z1)object0) instanceof F9.b) {
            Article article1 = this.getItem(v);
            if(article1 != null) {
                ((F9.b)(((z1)object0))).bind(article1, this.i, this.k, new i(this, v, 1));
            }
        }
        else if(((z1)object0) instanceof g) {
            Article article2 = this.getItem(v);
            if(article2 != null) {
                ((g)(((z1)object0))).bind(article2, this.i, this.k, new i(this, v, 0));
            }
        }
        else if(((z1)object0) instanceof h) {
            Article article3 = this.getItem(v);
            if(article3 != null) {
                ((h)(((z1)object0))).bind(article3, this.i, this.k, new i(this, v, 1));
            }
        }
        else if(((z1)object0) instanceof d) {
            ((d)(((z1)object0))).bind(this.f);
        }
    }

    public final void clear() {
        this.e = new ArrayList();
    }

    @Override  // Ld.b
    public Object createHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        if(v != 4) {
            switch(k.$EnumSwitchMapping$0[SearchType.Companion.getType(v).ordinal()]) {
                case 1: {
                    Context context0 = viewGroup0.getContext();
                    A.checkNotNullExpressionValue(context0, "getContext(...)");
                    return new a(new c(context0));
                }
                case 2: {
                    Context context1 = viewGroup0.getContext();
                    A.checkNotNullExpressionValue(context1, "getContext(...)");
                    return new F9.b(new e(context1));
                }
                case 3: {
                    Context context2 = viewGroup0.getContext();
                    A.checkNotNullExpressionValue(context2, "getContext(...)");
                    return new g(new F9.f(context2));
                }
                case 4: {
                    Context context3 = viewGroup0.getContext();
                    A.checkNotNullExpressionValue(context3, "getContext(...)");
                    return new h(new e(context3));
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        E9.f f0 = new E9.f(this, 1);
        return Ld.c.create$default(d.Companion, viewGroup0, true, f0, null, 8, null);
    }

    public final String getBoardType() {
        return this.h == SearchType.BOARD_ARTICLE || this.h == SearchType.BOARD_COMMENT ? "SEARCH" : "C";
    }

    public final Article getItem(int v) {
        return (Article)s0.getOrNull(this.e, v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        int v = this.e.size();
        return this.e.size() <= 0 || !this.g ? v : v + 1;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return v >= this.e.size() ? 4 : this.h.ordinal();
    }

    public final boolean getMoreItemRetryMode() {
        return this.f;
    }

    public final q9.b getMoreLoadListener() {
        return this.d;
    }

    public final f getOnArticleItemClickListener() {
        return this.b;
    }

    public final f getOnCommentItemClickListener() {
        return this.c;
    }

    @Override  // Ld.b
    public View getView(ViewGroup viewGroup0, int v, Object object0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(((z1)object0), "holder");
        A.checkNotNullExpressionValue(((z1)object0).itemView, "itemView");
        return ((z1)object0).itemView;
    }

    public final void initConditions(SearchType searchType0, String s, boolean z) {
        A.checkNotNullParameter(searchType0, "searchType");
        A.checkNotNullParameter(s, "searchAreaParam");
        this.clear();
        this.g = true;
        this.h = searchType0;
        this.i = s;
        this.k = z;
    }

    public final void setData(Articles articles0) {
        A.checkNotNullParameter(articles0, "articles");
        if(this.h.isNormalBoard()) {
            this.j = articles0.getTotalSize();
        }
        this.e.addAll(articles0.getArticle());
        List list0 = articles0.getArticle();
        A.checkNotNullExpressionValue(list0, "getArticle(...)");
        this.a(list0);
        q9.b b0 = this.d;
        if(b0 != null) {
            b0.stateNoMoreLoading(this.g);
        }
        this.notifyDataSetChanged();
    }

    public final void setMoreItemRetryMode(boolean z) {
        this.f = z;
    }

    public final void setMoreLoadListener(q9.b b0) {
        this.d = b0;
    }

    public final void setOnArticleItemClickListener(f f0) {
        this.b = f0;
    }

    public final void setOnCommentItemClickListener(f f0) {
        this.c = f0;
    }
}

