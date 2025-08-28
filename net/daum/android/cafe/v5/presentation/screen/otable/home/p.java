package net.daum.android.cafe.v5.presentation.screen.otable.home;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

public final class p implements b {
    public final e b;

    public p(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new p(e0);
    }

    public static void injectMainTabBarController(OtableHomeFragment otableHomeFragment0, MainTabBarController mainTabBarController0) {
        otableHomeFragment0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OtableHomeFragment)object0));
    }

    public void injectMembers(OtableHomeFragment otableHomeFragment0) {
        p.injectMainTabBarController(otableHomeFragment0, ((MainTabBarController)this.b.get()));
    }
}

