package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;

public final class c implements b {
    public c() {
        super();
    }

    public static c create() {
        return net.daum.android.cafe.v5.di.b.a;
    }

    public K8.c get() {
        return c.provideAddfileDownloadHelper();
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static K8.c provideAddfileDownloadHelper() {
        return (K8.c)d.checkNotNullFromProvides(a.INSTANCE.provideAddfileDownloadHelper());
    }
}

