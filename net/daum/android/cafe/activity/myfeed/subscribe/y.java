package net.daum.android.cafe.activity.myfeed.subscribe;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.di.components.homemain.d;

public final class y implements b {
    public final e b;

    public y(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new y(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((w)object0));
    }

    public void injectMembers(w w0) {
        y.injectViewModelStoreOwner(w0, ((d)this.b.get()));
    }

    public static void injectViewModelStoreOwner(w w0, d d0) {
        w0.viewModelStoreOwner = d0;
    }
}

