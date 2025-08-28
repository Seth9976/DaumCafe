package n9;

import Ib.a;
import dagger.internal.b;
import dagger.internal.e;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.view.CafeViewController;

public final class d implements b {
    public final e a;
    public final e b;

    public d(e e0, e e1) {
        super();
        this.a = e0;
        this.b = e1;
    }

    public static d create(e e0, e e1) {
        return new d(e0, e1);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public CafeViewController get() {
        return d.provideCafeViewController(((CafeActivity)this.a.get()), ((a)this.b.get()));
    }

    public static CafeViewController provideCafeViewController(CafeActivity cafeActivity0, a a0) {
        return (CafeViewController)dagger.internal.d.checkNotNullFromProvides(n9.a.INSTANCE.provideCafeViewController(cafeActivity0, a0));
    }
}

