package net.daum.android.cafe.activity.myfeed;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.homemain.HomeMainTooltip;
import net.daum.android.cafe.v5.di.components.homemain.d;

public final class v implements b {
    public final e b;
    public final e c;

    public v(e e0, e e1) {
        super();
        this.b = e0;
        this.c = e1;
    }

    public static b create(e e0, e e1) {
        return new v(e0, e1);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((MyFeedFragment)object0));
    }

    public void injectMembers(MyFeedFragment myFeedFragment0) {
        v.injectViewModelStoreOwner(myFeedFragment0, ((d)this.b.get()));
        v.injectTooltip(myFeedFragment0, ((HomeMainTooltip)this.c.get()));
    }

    public static void injectTooltip(MyFeedFragment myFeedFragment0, HomeMainTooltip homeMainTooltip0) {
        myFeedFragment0.tooltip = homeMainTooltip0;
    }

    public static void injectViewModelStoreOwner(MyFeedFragment myFeedFragment0, d d0) {
        myFeedFragment0.viewModelStoreOwner = d0;
    }
}

