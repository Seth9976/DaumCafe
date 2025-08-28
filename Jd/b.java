package jd;

import android.content.Context;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteEventHandler;

public final class b implements dagger.internal.b {
    public final e a;

    public b(e e0) {
        super();
        this.a = e0;
    }

    public static b create(e e0) {
        return new b(e0);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public OcafeFavoriteEventHandler get() {
        return b.provideOcafeFavoriteEventHandler(((Context)this.a.get()));
    }

    public static OcafeFavoriteEventHandler provideOcafeFavoriteEventHandler(Context context0) {
        return (OcafeFavoriteEventHandler)d.checkNotNullFromProvides(a.INSTANCE.provideOcafeFavoriteEventHandler(context0));
    }
}

