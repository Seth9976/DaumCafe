package net.daum.android.cafe.activity.cafe.search;

import dagger.internal.e;
import h7.b;

public final class n implements b {
    public final e b;

    public n(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new n(e0);
    }

    public static void injectDataStore(SearchContentsFragment searchContentsFragment0, net.daum.android.cafe.util.setting.b b0) {
        searchContentsFragment0.dataStore = b0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((SearchContentsFragment)object0));
    }

    public void injectMembers(SearchContentsFragment searchContentsFragment0) {
        n.injectDataStore(searchContentsFragment0, ((net.daum.android.cafe.util.setting.b)this.b.get()));
    }
}

