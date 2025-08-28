package net.daum.android.cafe.v5.presentation.screen.home.create;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class r implements d {
    public final HomeCreateActivity a;

    public r(HomeCreateActivity homeCreateActivity0) {
        super();
        this.a = homeCreateActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        HomeCreateActivity homeCreateActivity0 = this.a;
        if(!homeCreateActivity0.w) {
            homeCreateActivity0.w = true;
            ((k)(((u)homeCreateActivity0.generatedComponent()))).injectHomeCreateActivity(homeCreateActivity0);
        }
    }
}

