package net.daum.android.cafe;

import dagger.internal.e;
import net.daum.android.cafe.v5.di.P0;

public final class u implements e {
    @Override  // dagger.internal.e
    public Object get() {
        return P0.provideHomeMainViewModelStoreOwner();
    }
}

