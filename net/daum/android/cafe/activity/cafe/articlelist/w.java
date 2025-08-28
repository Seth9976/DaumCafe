package net.daum.android.cafe.activity.cafe.articlelist;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

public final class w implements b {
    public final e b;
    public final e c;

    public w(e e0, e e1) {
        super();
        this.b = e0;
        this.c = e1;
    }

    public static b create(e e0, e e1) {
        return new w(e0, e1);
    }

    public static void injectMainTabBarController(ArticleListFragment articleListFragment0, MainTabBarController mainTabBarController0) {
        articleListFragment0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((ArticleListFragment)object0));
    }

    public void injectMembers(ArticleListFragment articleListFragment0) {
        w.injectMainTabBarController(articleListFragment0, ((MainTabBarController)this.b.get()));
        w.injectReadStateManager(articleListFragment0, ((ReadStateManager)this.c.get()));
    }

    public static void injectReadStateManager(ArticleListFragment articleListFragment0, ReadStateManager readStateManager0) {
        articleListFragment0.readStateManager = readStateManager0;
    }
}

