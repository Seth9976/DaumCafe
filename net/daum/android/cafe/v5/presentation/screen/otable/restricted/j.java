package net.daum.android.cafe.v5.presentation.screen.otable.restricted;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

public final class j implements b {
    public final e b;

    public j(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new j(e0);
    }

    public static void injectMainTabBarController(OtableRestrictedHomeFragment otableRestrictedHomeFragment0, MainTabBarController mainTabBarController0) {
        otableRestrictedHomeFragment0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OtableRestrictedHomeFragment)object0));
    }

    public void injectMembers(OtableRestrictedHomeFragment otableRestrictedHomeFragment0) {
        j.injectMainTabBarController(otableRestrictedHomeFragment0, ((MainTabBarController)this.b.get()));
    }
}

