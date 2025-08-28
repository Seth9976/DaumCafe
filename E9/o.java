package E9;

import A3.b;
import Bb.h;
import F9.t;
import F9.w;
import Ib.X0;
import android.view.View;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.search.content.list.SearchType;
import net.daum.android.cafe.activity.cafe.search.f;
import net.daum.android.cafe.activity.cafe.search.j;
import net.daum.android.cafe.activity.cafe.search.s;
import net.daum.android.cafe.activity.cafe.search.v;
import net.daum.android.cafe.extension.P;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.d0;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.search.SearchArticleEntity;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class o implements e {
    public static final int $stable = 0;
    public static final n Companion = null;
    public static final int PAGE_ARTICLE = 0;
    public static final int PAGE_COMMENT = 1;
    public final X0 a;
    public final f b;
    public d c;
    public String d;
    public v e;
    public String f;
    public String g;

    static {
        o.Companion = new n(null);
        o.$stable = 8;
    }

    public o(X0 x00, f f0) {
        A.checkNotNullParameter(x00, "binding");
        A.checkNotNullParameter(f0, "bridge");
        super();
        this.a = x00;
        this.b = f0;
        this.d = "";
        this.e = s.from$default(v.Companion, null, null, 3, null);
        this.f = "";
        this.g = "";
        h h0 = new h(this, 1);
        x00.elSearch.setOnButtonClickListener(h0);
        x00.vpSearchResult.setOffscreenPageLimit(1);
        m m0 = new m(this);
        x00.vpSearchResult.registerOnPageChangeCallback(m0);
        w w0 = new w(f0);
        x00.vpSearchResult.setAdapter(w0);
        A.checkNotNullExpressionValue(x00.vpSearchResult, "vpSearchResult");
        P.enforceSingleScrollDirection(d0.getRecyclerView(x00.vpSearchResult));
        b b0 = new b(12);
        new u5.s(x00.tlSearchResult, x00.vpSearchResult, b0).attach();
        x00.llSearchResult.setImportantForAccessibility(4);
    }

    public static E9.b a(o o0) {
        return o0.b(o0.a.vpSearchResult.getCurrentItem());
    }

    public static final d access$getPresenter$p(o o0) {
        return o0.c;
    }

    public static final boolean access$hasResultInCurrentView(o o0, int v) {
        E9.b b0 = o0.b(v);
        return b0 == null ? false : ((t)b0).hasResult(o0.d, o0.e);
    }

    public final E9.b b(int v) {
        A.checkNotNullExpressionValue(this.a.vpSearchResult, "vpSearchResult");
        z1 z10 = d0.getRecyclerView(this.a.vpSearchResult).findViewHolderForAdapterPosition(v);
        View view0 = z10 == null ? null : z10.itemView;
        return view0 instanceof E9.b ? ((E9.b)view0) : null;
    }

    @Override  // E9.e
    public void displayErrorLayout(boolean z) {
        ((j)this.b).displayErrorLayout(z);
        X0 x00 = this.a;
        if(z) {
            x00.elSearch.show(ErrorLayoutType.SEARCH_CONTENT_BAD_NETWORK);
            return;
        }
        x00.elSearch.hide();
    }

    @Override  // E9.e
    public void displayProgress(boolean z) {
        X0 x00 = this.a;
        if(z) {
            x00.plSearch.show();
            return;
        }
        x00.plSearch.hide();
    }

    @Override  // E9.e
    public SearchArticleEntity getSearchArticleEntity() {
        E9.b b0 = o.a(this);
        return b0 == null ? null : ((t)b0).getSearchArticleEntity();
    }

    @Override  // E9.e
    public void initDefaultParams(v v0) {
        SearchType searchType0;
        A.checkNotNullParameter(v0, "uiState");
        this.e = v0;
        E9.b b0 = o.a(this);
        if(b0 != null) {
            Board board0 = v0.getSelectedBoard();
            int v1 = this.a.vpSearchResult.getCurrentItem();
            if(board0 == null || !board0.isMemoBoard()) {
                searchType0 = v1 == 0 ? SearchType.BOARD_ARTICLE : SearchType.BOARD_COMMENT;
            }
            else if(v1 == 0) {
                searchType0 = SearchType.MEMO_ARTICLE;
            }
            else {
                searchType0 = SearchType.MEMO_COMMENT;
            }
            if(this.f.length() > 0 && searchType0.isBoardArticle()) {
                ((t)b0).setHeadContOnce(searchType0, this.f, this.g);
                this.f = "";
                this.g = "";
            }
            ((t)b0).setDefaultParamsWith(searchType0, v0);
        }
    }

    @Override  // E9.e
    public boolean isSearchTabArticle() {
        return this.a.vpSearchResult.getCurrentItem() == 0;
    }

    @Override  // E9.e
    public void setMoreItemRetryMode() {
        E9.b b0 = o.a(this);
        if(b0 != null) {
            ((t)b0).setMoreItemRetryMode();
        }
    }

    @Override  // E9.e
    public void setPresenter(d d0) {
        A.checkNotNullParameter(d0, "presenter");
        this.c = d0;
    }

    @Override  // E9.e
    public void setSelectedHeadCont(String s, String s1) {
        A.checkNotNullParameter(s, "selectedHeadCont");
        A.checkNotNullParameter(s1, "selectedSortOption");
        this.f = s;
        this.g = s1;
    }

    @Override  // E9.e
    public void showEmptyResultLayout(String s, int v) {
        A.checkNotNullParameter(s, "query");
        E9.b b0 = this.b(v);
        if(b0 != null) {
            ((t)b0).showEmptyResultLayout(s);
        }
    }

    @Override  // E9.e
    public void showSearchResultLayout(boolean z) {
        ViewKt.setVisibleOrGone(this.a.llSearchResult, z);
        this.a.llSearchResult.setImportantForAccessibility((z ? 2 : 4));
    }

    @Override  // E9.e
    public void updateBottomPadding() {
        ((j)this.b).updateResultViewBottomPadding();
    }

    @Override  // E9.e
    public void updateData(Articles articles0, String s, int v) {
        A.checkNotNullParameter(articles0, "articles");
        A.checkNotNullParameter(s, "query");
        this.d = s;
        E9.b b0 = this.b(v);
        if(b0 != null) {
            ((t)b0).updateData(articles0, s);
        }
    }

    @Override  // E9.e
    public void updateMoreData(Articles articles0, int v) {
        A.checkNotNullParameter(articles0, "articles");
        E9.b b0 = this.b(v);
        if(b0 != null) {
            ((t)b0).updateMoreData(articles0);
        }
    }

    @Override  // E9.e
    public void updateResultViewBottomPadding(int v) {
        E9.b b0 = o.a(this);
        if(b0 != null) {
            ((t)b0).resultEmptyViewBottomPadding(v);
        }
    }
}

