package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import net.daum.android.cafe.activity.myfeed.bookmark.d;

public final class y0 implements b {
    public final w0 a;

    public y0(w0 w00) {
        super();
        this.a = w00;
    }

    public static y0 create(w0 w00) {
        return new y0(w00);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public d get() {
        return y0.provideBookmarkEventBus(this.a);
    }

    public static d provideBookmarkEventBus(w0 w00) {
        return (d)dagger.internal.d.checkNotNullFromProvides(w00.provideBookmarkEventBus());
    }
}

