package net.daum.android.cafe.activity.popular.view;

import dagger.internal.e;
import h7.b;

public final class x implements b {
    public final e b;

    public x(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new x(e0);
    }

    public static void injectAdLoaders(PopularListFragment popularListFragment0, net.daum.android.cafe.activity.popular.usecase.e e0) {
        popularListFragment0.adLoaders = e0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((PopularListFragment)object0));
    }

    public void injectMembers(PopularListFragment popularListFragment0) {
        x.injectAdLoaders(popularListFragment0, ((net.daum.android.cafe.activity.popular.usecase.e)this.b.get()));
    }
}

