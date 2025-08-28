package net.daum.android.cafe.activity.homemain;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class g implements d {
    public final HomeMainActivity a;

    public g(HomeMainActivity homeMainActivity0) {
        super();
        this.a = homeMainActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        HomeMainActivity homeMainActivity0 = this.a;
        if(!homeMainActivity0.w) {
            homeMainActivity0.w = true;
            ((k)(((w)homeMainActivity0.generatedComponent()))).injectHomeMainActivity(homeMainActivity0);
        }
    }
}

