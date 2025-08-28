package n9;

import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.activity.cafe.CafeActivity;

public final class c implements b {
    public final e a;

    public c(e e0) {
        super();
        this.a = e0;
    }

    public static c create(e e0) {
        return new c(e0);
    }

    public Kd.c get() {
        return c.provideCafeProgressDialog(((CafeActivity)this.a.get()));
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static Kd.c provideCafeProgressDialog(CafeActivity cafeActivity0) {
        return (Kd.c)d.checkNotNullFromProvides(a.INSTANCE.provideCafeProgressDialog(cafeActivity0));
    }
}

