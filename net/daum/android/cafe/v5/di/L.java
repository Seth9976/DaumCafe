package net.daum.android.cafe.v5.di;

import android.content.Context;
import androidx.work.V;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;

public final class l implements b {
    public final e a;

    public l(e e0) {
        super();
        this.a = e0;
    }

    public static l create(e e0) {
        return new l(e0);
    }

    public V get() {
        return l.provideWorkManager(((Context)this.a.get()));
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static V provideWorkManager(Context context0) {
        return (V)d.checkNotNullFromProvides(h.INSTANCE.provideWorkManager(context0));
    }
}

