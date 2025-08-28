package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import Ib.T0;
import U7.l;
import gb.m;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.articlelist.InitLoadingStatus;
import net.daum.android.cafe.activity.cafe.articlelist.MoreLoadingStatus;
import net.daum.android.cafe.activity.cafe.home.tabs.best.a;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class b implements l {
    public final int b;
    public final RecentArticleFragment c;

    public b(RecentArticleFragment recentArticleFragment0, int v) {
        this.b = v;
        this.c = recentArticleFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                List list0 = ((Articles)object0).getArticle();
                A.checkNotNullExpressionValue(list0, "getArticle(...)");
                this.c.u.setNotice(list0);
                this.c.u.setCafeInfo(((Articles)object0).getCafeInfo());
                return L.INSTANCE;
            }
            case 1: {
                this.c.w.setCafeInfo(((Articles)object0).getCafeInfo());
                List list1 = ((Articles)object0).getArticle();
                A.checkNotNullExpressionValue(list1, "getArticle(...)");
                this.c.w.setArticles(list1);
                ErrorLayoutType errorLayoutType0 = ((Articles)object0).getArticle().isEmpty() ? ErrorLayoutType.EMPTY_ARTICLE : ErrorLayoutType.NONE;
                this.c.m(errorLayoutType0);
                return L.INSTANCE;
            }
            case 2: {
                RecentArticleFragment recentArticleFragment0 = this.c;
                T0 t00 = null;
                switch((((InitLoadingStatus)object0) == null ? -1 : d.$EnumSwitchMapping$0[((InitLoadingStatus)object0).ordinal()])) {
                    case 1: {
                        T0 t01 = recentArticleFragment0.t;
                        if(t01 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            t00 = t01;
                        }
                        t00.fragmentRecentArticleLayoutRefreshList.setRefreshing(true);
                        return L.INSTANCE;
                    }
                    case 2: {
                        recentArticleFragment0.u.setNoticeExpanded(false);
                        return L.INSTANCE;
                    }
                    case 3: {
                        T0 t02 = recentArticleFragment0.t;
                        if(t02 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            t00 = t02;
                        }
                        m m0 = new m(recentArticleFragment0, 9);
                        t00.fragmentRecentArticleLayoutRefreshList.postDelayed(m0, 500L);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 3: {
                RecentArticleFragment recentArticleFragment1 = this.c;
                switch((((MoreLoadingStatus)object0) == null ? -1 : d.$EnumSwitchMapping$1[((MoreLoadingStatus)object0).ordinal()])) {
                    case 1: {
                        recentArticleFragment1.x.showLoadMoreRetryBtn(true);
                        int v = recentArticleFragment1.y.getItemCount();
                        T0 t03 = recentArticleFragment1.t;
                        if(t03 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                            t03 = null;
                        }
                        a a0 = new a(t03.fragmentRecentArticleList, v - 1, 3);
                        t03.fragmentRecentArticleList.post(a0);
                        return L.INSTANCE;
                    }
                    case 2: {
                        recentArticleFragment1.x.setLoadMore(true);
                        return L.INSTANCE;
                    }
                    case 3: {
                        recentArticleFragment1.x.setLoadMore(false);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 4: {
                Void void0 = (Void)object0;
                T0 t04 = this.c.t;
                if(t04 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    t04 = null;
                }
                t04.fragmentRecentArticleList.scrollToPosition(0);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNull(((ErrorLayoutType)object0));
                this.c.m(((ErrorLayoutType)object0));
                return L.INSTANCE;
            }
        }
    }
}

