package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager;

public final class k implements b {
    public final e b;

    public k(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new k(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((ImageGridArticleFragment)object0));
    }

    public void injectMembers(ImageGridArticleFragment imageGridArticleFragment0) {
        k.injectReadStateManager(imageGridArticleFragment0, ((ReadStateManager)this.b.get()));
    }

    public static void injectReadStateManager(ImageGridArticleFragment imageGridArticleFragment0, ReadStateManager readStateManager0) {
        imageGridArticleFragment0.readStateManager = readStateManager0;
    }
}

