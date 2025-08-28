package net.daum.android.cafe.activity.cafe.home.base;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

public final class k implements b {
    public final e b;

    public k(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new k(e0);
    }

    public static void injectMainTabBarController(CafeHomeFragment cafeHomeFragment0, MainTabBarController mainTabBarController0) {
        cafeHomeFragment0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((CafeHomeFragment)object0));
    }

    public void injectMembers(CafeHomeFragment cafeHomeFragment0) {
        k.injectMainTabBarController(cafeHomeFragment0, ((MainTabBarController)this.b.get()));
    }
}

