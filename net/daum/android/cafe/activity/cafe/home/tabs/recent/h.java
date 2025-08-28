package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager;

public final class h implements b {
    public final e b;

    public h(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new h(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((RecentArticleFragment)object0));
    }

    public void injectMembers(RecentArticleFragment recentArticleFragment0) {
        h.injectReadStateManager(recentArticleFragment0, ((ReadStateManager)this.b.get()));
    }

    public static void injectReadStateManager(RecentArticleFragment recentArticleFragment0, ReadStateManager readStateManager0) {
        recentArticleFragment0.readStateManager = readStateManager0;
    }
}

