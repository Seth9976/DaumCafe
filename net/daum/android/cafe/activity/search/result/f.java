package net.daum.android.cafe.activity.search.result;

import android.os.Handler;
import dagger.internal.e;
import h7.b;

public final class f implements b {
    public final e b;

    public f(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new f(e0);
    }

    public static void injectHandler(SearchResultFragment searchResultFragment0, Handler handler0) {
        searchResultFragment0.handler = handler0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((SearchResultFragment)object0));
    }

    public void injectMembers(SearchResultFragment searchResultFragment0) {
        f.injectHandler(searchResultFragment0, ((Handler)this.b.get()));
    }
}

