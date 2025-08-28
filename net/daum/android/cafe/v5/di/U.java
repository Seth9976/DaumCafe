package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;
import ub.a;

public final class u implements b {
    public u() {
        super();
    }

    public static u create() {
        return t.a;
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public a get() {
        return u.provideCafeDraftArticleApi();
    }

    public static a provideCafeDraftArticleApi() {
        return (a)d.checkNotNullFromProvides(o.INSTANCE.provideCafeDraftArticleApi());
    }
}

