package net.daum.android.cafe.activity.cafe.home.tabs.best;

import Ib.U;
import U7.l;
import gb.m;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.articlelist.InitLoadingStatus;
import net.daum.android.cafe.activity.cafe.articlelist.MoreLoadingStatus;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class b implements l {
    public final int b;
    public final BestArticleFragment c;

    public b(BestArticleFragment bestArticleFragment0, int v) {
        this.b = v;
        this.c = bestArticleFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                this.c.u.setCafeInfo(((Articles)object0).getCafeInfo());
                List list0 = ((Articles)object0).getArticle();
                A.checkNotNullExpressionValue(list0, "getArticle(...)");
                this.c.u.setArticles(list0);
                ErrorLayoutType errorLayoutType0 = ((Articles)object0).getArticle().isEmpty() ? ErrorLayoutType.EMPTY_ARTICLE : ErrorLayoutType.NONE;
                this.c.m(errorLayoutType0);
                return L.INSTANCE;
            }
            case 1: {
                BestArticleFragment bestArticleFragment0 = this.c;
                U u0 = null;
                switch((((InitLoadingStatus)object0) == null ? -1 : d.$EnumSwitchMapping$0[((InitLoadingStatus)object0).ordinal()])) {
                    case 1: {
                        U u1 = bestArticleFragment0.s;
                        if(u1 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            u0 = u1;
                        }
                        u0.fragmentBestArticleLayoutRefreshList.setRefreshing(true);
                        return L.INSTANCE;
                    }
                    case 2: {
                        U u2 = bestArticleFragment0.s;
                        if(u2 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            u0 = u2;
                        }
                        m m0 = new m(bestArticleFragment0, 6);
                        u0.fragmentBestArticleLayoutRefreshList.postDelayed(m0, 500L);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 2: {
                BestArticleFragment bestArticleFragment1 = this.c;
                switch((((MoreLoadingStatus)object0) == null ? -1 : d.$EnumSwitchMapping$1[((MoreLoadingStatus)object0).ordinal()])) {
                    case 1: {
                        bestArticleFragment1.v.showLoadMoreRetryBtn(true);
                        int v = bestArticleFragment1.w.getItemCount();
                        U u3 = bestArticleFragment1.s;
                        if(u3 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                            u3 = null;
                        }
                        a a0 = new a(u3.fragmentBestArticleList, v - 1, 0);
                        u3.fragmentBestArticleList.post(a0);
                        return L.INSTANCE;
                    }
                    case 2: {
                        bestArticleFragment1.v.setLoadMore(true);
                        return L.INSTANCE;
                    }
                    case 3: {
                        bestArticleFragment1.v.setLoadMore(false);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 3: {
                Void void0 = (Void)object0;
                U u4 = this.c.s;
                if(u4 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    u4 = null;
                }
                u4.fragmentBestArticleList.scrollToPosition(0);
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

