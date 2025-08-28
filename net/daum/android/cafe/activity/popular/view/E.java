package net.daum.android.cafe.activity.popular.view;

import android.os.Bundle;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.x;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;

public final class e implements x {
    public final PopularFragment a;

    public e(PopularFragment popularFragment0) {
        super();
        this.a = popularFragment0;
    }

    @Override  // androidx.navigation.x
    public final void onDestinationChanged(NavController navController0, NavDestination navDestination0, Bundle bundle0) {
        A.checkNotNullParameter(navController0, "<unused var>");
        A.checkNotNullParameter(navDestination0, "destination");
        this.a.getMainTabBarController().setTabBarVisible(navDestination0.getId() == T0.popularMainFragment);
    }
}

