package net.daum.android.cafe.activity.cafe.home.tabs.best;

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
        this.injectMembers(((BestArticleFragment)object0));
    }

    public void injectMembers(BestArticleFragment bestArticleFragment0) {
        h.injectReadStateManager(bestArticleFragment0, ((ReadStateManager)this.b.get()));
    }

    public static void injectReadStateManager(BestArticleFragment bestArticleFragment0, ReadStateManager readStateManager0) {
        bestArticleFragment0.readStateManager = readStateManager0;
    }
}

