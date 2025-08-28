package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.data.repository.T;

public final class n implements b {
    public final e a;

    public n(e e0) {
        super();
        this.a = e0;
    }

    public static n create(e e0) {
        return new n(e0);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public T get() {
        return n.provideOcafeUserStatusRepository(((OcafeUserStatusController)this.a.get()));
    }

    public static T provideOcafeUserStatusRepository(OcafeUserStatusController ocafeUserStatusController0) {
        return (T)d.checkNotNullFromProvides(m.INSTANCE.provideOcafeUserStatusRepository(ocafeUserStatusController0));
    }
}

