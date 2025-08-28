package net.daum.android.cafe.activity.myfeed;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.di.components.homemain.d;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

public final class j implements b {
    public final e b;
    public final e c;

    public j(e e0, e e1) {
        super();
        this.b = e0;
        this.c = e1;
    }

    public static b create(e e0, e e1) {
        return new j(e0, e1);
    }

    public static void injectMainTabBarController(MyFeedActivity myFeedActivity0, MainTabBarController mainTabBarController0) {
        myFeedActivity0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((MyFeedActivity)object0));
    }

    public void injectMembers(MyFeedActivity myFeedActivity0) {
        j.injectViewModelStoreOwner(myFeedActivity0, ((d)this.b.get()));
        j.injectMainTabBarController(myFeedActivity0, ((MainTabBarController)this.c.get()));
    }

    public static void injectViewModelStoreOwner(MyFeedActivity myFeedActivity0, d d0) {
        myFeedActivity0.viewModelStoreOwner = d0;
    }
}

