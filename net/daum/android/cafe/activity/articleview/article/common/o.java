package net.daum.android.cafe.activity.articleview.article.common;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.myfeed.bookmark.d;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

public final class o implements b {
    public final e b;
    public final e c;
    public final e d;

    public o(e e0, e e1, e e2) {
        super();
        this.b = e0;
        this.c = e1;
        this.d = e2;
    }

    public static b create(e e0, e e1, e e2) {
        return new o(e0, e1, e2);
    }

    public static void injectBookmarkEventBus(CafeArticleViewFragment cafeArticleViewFragment0, d d0) {
        cafeArticleViewFragment0.bookmarkEventBus = d0;
    }

    public static void injectInterestArticleEventBus(CafeArticleViewFragment cafeArticleViewFragment0, net.daum.android.cafe.activity.setting.interest.d d0) {
        cafeArticleViewFragment0.interestArticleEventBus = d0;
    }

    public static void injectMainTabBarController(CafeArticleViewFragment cafeArticleViewFragment0, MainTabBarController mainTabBarController0) {
        cafeArticleViewFragment0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((CafeArticleViewFragment)object0));
    }

    public void injectMembers(CafeArticleViewFragment cafeArticleViewFragment0) {
        o.injectMainTabBarController(cafeArticleViewFragment0, ((MainTabBarController)this.b.get()));
        o.injectBookmarkEventBus(cafeArticleViewFragment0, ((d)this.c.get()));
        o.injectInterestArticleEventBus(cafeArticleViewFragment0, ((net.daum.android.cafe.activity.setting.interest.d)this.d.get()));
    }
}

