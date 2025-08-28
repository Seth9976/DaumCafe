package net.daum.android.cafe.activity.homemain;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.di.components.homemain.c;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteEventHandler;

public final class x implements b {
    public final e b;
    public final e c;
    public final e d;
    public final e e;

    public x(e e0, e e1, e e2, e e3) {
        super();
        this.b = e0;
        this.c = e1;
        this.d = e2;
        this.e = e3;
    }

    public static b create(e e0, e e1, e e2, e e3) {
        return new x(e0, e1, e2, e3);
    }

    public static void injectHomeMainComponentManager(HomeMainActivity homeMainActivity0, c c0) {
        homeMainActivity0.homeMainComponentManager = c0;
    }

    public static void injectMainTabBarController(HomeMainActivity homeMainActivity0, MainTabBarController mainTabBarController0) {
        homeMainActivity0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((HomeMainActivity)object0));
    }

    public void injectMembers(HomeMainActivity homeMainActivity0) {
        x.injectMainTabBarController(homeMainActivity0, ((MainTabBarController)this.b.get()));
        x.injectOcafeFavoriteEventHandler(homeMainActivity0, ((OcafeFavoriteEventHandler)this.c.get()));
        x.injectUserStatusEventCollector(homeMainActivity0, ((y)this.d.get()));
        x.injectHomeMainComponentManager(homeMainActivity0, ((c)this.e.get()));
    }

    public static void injectOcafeFavoriteEventHandler(HomeMainActivity homeMainActivity0, OcafeFavoriteEventHandler ocafeFavoriteEventHandler0) {
        homeMainActivity0.ocafeFavoriteEventHandler = ocafeFavoriteEventHandler0;
    }

    public static void injectUserStatusEventCollector(HomeMainActivity homeMainActivity0, y y0) {
        homeMainActivity0.userStatusEventCollector = y0;
    }
}

