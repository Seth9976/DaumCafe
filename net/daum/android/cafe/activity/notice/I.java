package net.daum.android.cafe.activity.notice;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

public final class i implements b {
    public final e b;

    public i(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new i(e0);
    }

    public static void injectMainTabBarController(MyNoticeActivity myNoticeActivity0, MainTabBarController mainTabBarController0) {
        myNoticeActivity0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((MyNoticeActivity)object0));
    }

    public void injectMembers(MyNoticeActivity myNoticeActivity0) {
        i.injectMainTabBarController(myNoticeActivity0, ((MainTabBarController)this.b.get()));
    }
}

