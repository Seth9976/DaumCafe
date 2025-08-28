package net.daum.android.cafe.activity.cafe.search;

import E9.e;
import E9.l;
import G9.d;
import G9.o;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.search.suggest.b;
import net.daum.android.cafe.activity.cafe.search.suggest.c;
import net.daum.android.cafe.activity.cafe.search.suggest.i;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Member;
import xd.m;

public final class j implements f {
    public final SearchContentsFragment a;

    public j(SearchContentsFragment searchContentsFragment0) {
        super();
        this.a = searchContentsFragment0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void checkHeaderViewExpandForce() {
        d d0 = this.a.w;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
            d0 = null;
        }
        ((o)d0).expandWhenListTouchUp();
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void closeSearchFragment() {
        this.a.j();
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void displayErrorLayout(boolean z) {
        SearchContentsFragment searchContentsFragment0 = this.a;
        d d0 = searchContentsFragment0.w;
        e e0 = null;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
            d0 = null;
        }
        ((o)d0).toggleHeaderWhenShowErrorLayout(z);
        e e1 = searchContentsFragment0.x;
        if(e1 == null) {
            A.throwUninitializedPropertyAccessException("searchView");
        }
        else {
            e0 = e1;
        }
        ((E9.o)e0).showSearchResultLayout(!z);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void displayStateSearchResult(boolean z) {
        SearchContentsFragment searchContentsFragment0 = this.a;
        c c0 = searchContentsFragment0.u;
        d d0 = null;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("historyView");
            c0 = null;
        }
        ((i)c0).displayHistoryLayout(!z);
        e e0 = searchContentsFragment0.x;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("searchView");
            e0 = null;
        }
        ((E9.o)e0).showSearchResultLayout(z);
        d d1 = searchContentsFragment0.w;
        if(d1 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
        }
        else {
            d0 = d1;
        }
        ((o)d0).setLayoutStateSearchResult(z);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void expandHeaderView() {
        d d0 = this.a.w;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
            d0 = null;
        }
        ((o)d0).expandAppbar();
        this.updateResultViewBottomPadding();
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void requestGoArticle(Article article0) {
        A.checkNotNullParameter(article0, "article");
        SearchContentsFragment searchContentsFragment0 = this.a;
        E9.d d0 = searchContentsFragment0.y;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("searchPresenter");
            d0 = null;
        }
        ((l)d0).makeFullArticle(article0, new net.daum.android.cafe.activity.cafe.search.i(searchContentsFragment0, 1));
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void requestGoComment(Article article0) {
        A.checkNotNullParameter(article0, "article");
        SearchContentsFragment searchContentsFragment0 = this.a;
        E9.d d0 = searchContentsFragment0.y;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("searchPresenter");
            d0 = null;
        }
        ((l)d0).makeFullArticle(article0, new net.daum.android.cafe.activity.cafe.search.i(searchContentsFragment0, 0));
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void requestGoCommentFromArticle(Article article0) {
        A.checkNotNullParameter(article0, "article");
        SearchContentsFragment searchContentsFragment0 = this.a;
        E9.d d0 = searchContentsFragment0.y;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("searchPresenter");
            d0 = null;
        }
        ((l)d0).makeFullArticle(article0, new net.daum.android.cafe.activity.cafe.search.i(searchContentsFragment0, 2));
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void requestGoKeywordNotice() {
        SearchContentsFragment searchContentsFragment0 = this.a;
        Context context0 = searchContentsFragment0.getContext();
        if(context0 == null) {
            return;
        }
        Member member0 = searchContentsFragment0.m().getMember();
        d d0 = null;
        if(member0 != null && !member0.isGuest()) {
            d d1 = searchContentsFragment0.w;
            if(d1 == null) {
                A.throwUninitializedPropertyAccessException("headerView");
            }
            else {
                d0 = d1;
            }
            ((o)d0).requestQuery(new Q9.f(3, context0, searchContentsFragment0));
            return;
        }
        new m(context0, 0, 2, null).setTitle(Z0.SearchContent_alert_need_join_for_keyword).setPositiveButton(Z0.SearchContent_alert_allow_join, new Bb.m(13, searchContentsFragment0, context0)).setNegativeButton(Z0.cancel, new g9.e(18)).setCancelable(true).show();
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void requestResultViewInnerSearch() {
        E9.d d0 = this.a.y;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("searchPresenter");
            d0 = null;
        }
        ((l)d0).requestInnerSearch();
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void requestSearch(String s) {
        A.checkNotNullParameter(s, "query");
        SearchContentsFragment searchContentsFragment0 = this.a;
        searchContentsFragment0.z = true;
        E9.d d0 = searchContentsFragment0.y;
        b b0 = null;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("searchPresenter");
            d0 = null;
        }
        ((l)d0).startSearchFromHeader(((v)searchContentsFragment0.m().getUiState().getValue()), s);
        b b1 = searchContentsFragment0.v;
        if(b1 == null) {
            A.throwUninitializedPropertyAccessException("historyPresenter");
        }
        else {
            b0 = b1;
        }
        ((net.daum.android.cafe.activity.cafe.search.suggest.f)b0).addSearchHistory(s);
        this.displayStateSearchResult(true);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void selectSearchQuery(String s) {
        A.checkNotNullParameter(s, "query");
        SearchContentsFragment searchContentsFragment0 = this.a;
        searchContentsFragment0.z = true;
        E9.d d0 = searchContentsFragment0.y;
        d d1 = null;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("searchPresenter");
            d0 = null;
        }
        ((l)d0).startSearchFromHeader(((v)searchContentsFragment0.m().getUiState().getValue()), s);
        d d2 = searchContentsFragment0.w;
        if(d2 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
        }
        else {
            d1 = d2;
        }
        ((o)d1).setInputText(s);
        this.displayStateSearchResult(true);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void showDetailedSearchTooltip() {
        SearchContentsFragment searchContentsFragment0 = this.a;
        if(searchContentsFragment0.isAdded()) {
            d d0 = searchContentsFragment0.w;
            if(d0 == null) {
                A.throwUninitializedPropertyAccessException("headerView");
                d0 = null;
            }
            ((o)d0).showDetailedSearchTooltipIfNeed();
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.f
    public void updateResultViewBottomPadding() {
        SearchContentsFragment searchContentsFragment0 = this.a;
        e e0 = searchContentsFragment0.x;
        d d0 = null;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("searchView");
            e0 = null;
        }
        d d1 = searchContentsFragment0.w;
        if(d1 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
        }
        else {
            d0 = d1;
        }
        ((E9.o)e0).updateResultViewBottomPadding(((o)d0).getMeasuredHeaderViewHeight());
    }
}

