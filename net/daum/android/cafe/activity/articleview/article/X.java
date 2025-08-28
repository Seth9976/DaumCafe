package net.daum.android.cafe.activity.articleview.article;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.myfeed.bookmark.d;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

public final class x implements b {
    public final e b;
    public final e c;

    public x(e e0, e e1) {
        super();
        this.b = e0;
        this.c = e1;
    }

    public static b create(e e0, e e1) {
        return new x(e0, e1);
    }

    public static void injectBookmarkEventBus(ArticleViewFragment articleViewFragment0, d d0) {
        articleViewFragment0.bookmarkEventBus = d0;
    }

    public static void injectMainTabBarController(ArticleViewFragment articleViewFragment0, MainTabBarController mainTabBarController0) {
        articleViewFragment0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((ArticleViewFragment)object0));
    }

    public void injectMembers(ArticleViewFragment articleViewFragment0) {
        x.injectMainTabBarController(articleViewFragment0, ((MainTabBarController)this.b.get()));
        x.injectBookmarkEventBus(articleViewFragment0, ((d)this.c.get()));
    }
}

