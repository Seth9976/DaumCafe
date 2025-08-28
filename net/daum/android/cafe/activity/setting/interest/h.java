package net.daum.android.cafe.activity.setting.interest;

import dagger.internal.e;
import h7.b;

public final class h implements b {
    public final e b;

    public h(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new h(e0);
    }

    public static void injectInterestArticleEventBus(f f0, d d0) {
        f0.s = d0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((f)object0));
    }

    public void injectMembers(f f0) {
        h.injectInterestArticleEventBus(f0, ((d)this.b.get()));
    }
}

