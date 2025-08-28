package net.daum.android.cafe.activity.popular.table;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.presentation.screen.composable.util.l;

public final class s implements b {
    public final e b;

    public s(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new s(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((PopularTableListLayerFragment)object0));
    }

    public void injectMembers(PopularTableListLayerFragment popularTableListLayerFragment0) {
        s.injectNavigator(popularTableListLayerFragment0, ((l)this.b.get()));
    }

    public static void injectNavigator(PopularTableListLayerFragment popularTableListLayerFragment0, l l0) {
        popularTableListLayerFragment0.navigator = l0;
    }
}

