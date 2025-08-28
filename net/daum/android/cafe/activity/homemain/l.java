package net.daum.android.cafe.activity.homemain;

import android.os.Bundle;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.x;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class l implements x {
    public final HomeMainActivity a;

    public l(HomeMainActivity homeMainActivity0) {
        super();
        this.a = homeMainActivity0;
    }

    @Override  // androidx.navigation.x
    public final void onDestinationChanged(NavController navController0, NavDestination navDestination0, Bundle bundle0) {
        A.checkNotNullParameter(navController0, "<unused var>");
        A.checkNotNullParameter(navDestination0, "destination");
        MainTab mainTab0 = MainTab.Companion.findByNavId(navDestination0.getId());
        if(mainTab0 != null) {
            this.a.getMainTabBarController().setTabSelected(mainTab0);
        }
    }
}

