package n9;

import Ib.a;
import dagger.internal.b;
import dagger.internal.d;
import net.daum.android.cafe.activity.cafe.CafeActivity;

public final class e implements b {
    public final dagger.internal.e a;

    public e(dagger.internal.e e0) {
        super();
        this.a = e0;
    }

    public static e create(dagger.internal.e e0) {
        return new e(e0);
    }

    public a get() {
        return e.provideViewBinding(((CafeActivity)this.a.get()));
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static a provideViewBinding(CafeActivity cafeActivity0) {
        return (a)d.checkNotNullFromProvides(n9.a.INSTANCE.provideViewBinding(cafeActivity0));
    }
}

