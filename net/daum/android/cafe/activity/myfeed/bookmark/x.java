package net.daum.android.cafe.activity.myfeed.bookmark;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

public final class x implements b {
    public final e b;
    public final e c;
    public final e d;

    public x(e e0, e e1, e e2) {
        super();
        this.b = e0;
        this.c = e1;
        this.d = e2;
    }

    public static b create(e e0, e e1, e e2) {
        return new x(e0, e1, e2);
    }

    public static void injectBookmarkEventBus(BookmarkFragment bookmarkFragment0, d d0) {
        bookmarkFragment0.bookmarkEventBus = d0;
    }

    public static void injectMainTabBarController(BookmarkFragment bookmarkFragment0, MainTabBarController mainTabBarController0) {
        bookmarkFragment0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((BookmarkFragment)object0));
    }

    public void injectMembers(BookmarkFragment bookmarkFragment0) {
        x.injectViewModelStoreOwner(bookmarkFragment0, ((net.daum.android.cafe.v5.di.components.homemain.d)this.b.get()));
        x.injectBookmarkEventBus(bookmarkFragment0, ((d)this.c.get()));
        x.injectMainTabBarController(bookmarkFragment0, ((MainTabBarController)this.d.get()));
    }

    public static void injectViewModelStoreOwner(BookmarkFragment bookmarkFragment0, net.daum.android.cafe.v5.di.components.homemain.d d0) {
        bookmarkFragment0.viewModelStoreOwner = d0;
    }
}

