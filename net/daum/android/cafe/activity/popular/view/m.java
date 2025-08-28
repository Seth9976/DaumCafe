package net.daum.android.cafe.activity.popular.view;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

public final class m implements b {
    public final e b;

    public m(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new m(e0);
    }

    public static void injectMainTabBarController(PopularFragment popularFragment0, MainTabBarController mainTabBarController0) {
        popularFragment0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((PopularFragment)object0));
    }

    public void injectMembers(PopularFragment popularFragment0) {
        m.injectMainTabBarController(popularFragment0, ((MainTabBarController)this.b.get()));
    }
}

