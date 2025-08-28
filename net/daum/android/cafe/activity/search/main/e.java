package net.daum.android.cafe.activity.search.main;

import h7.b;
import net.daum.android.cafe.activity.homemain.HomeMainTooltip;

public final class e implements b {
    public final dagger.internal.e b;

    public e(dagger.internal.e e0) {
        super();
        this.b = e0;
    }

    public static b create(dagger.internal.e e0) {
        return new e(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((SearchMainFragment)object0));
    }

    public void injectMembers(SearchMainFragment searchMainFragment0) {
        e.injectTooltip(searchMainFragment0, ((HomeMainTooltip)this.b.get()));
    }

    public static void injectTooltip(SearchMainFragment searchMainFragment0, HomeMainTooltip homeMainTooltip0) {
        searchMainFragment0.tooltip = homeMainTooltip0;
    }
}

