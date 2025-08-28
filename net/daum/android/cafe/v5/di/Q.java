package net.daum.android.cafe.v5.di;

import android.content.Context;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;

public final class q implements b {
    public final e a;

    public q(e e0) {
        super();
        this.a = e0;
    }

    public static q create(e e0) {
        return new q(e0);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public vb.b get() {
        return q.provideBitmapUtils(((Context)this.a.get()));
    }

    public static vb.b provideBitmapUtils(Context context0) {
        return (vb.b)d.checkNotNullFromProvides(o.INSTANCE.provideBitmapUtils(context0));
    }
}

