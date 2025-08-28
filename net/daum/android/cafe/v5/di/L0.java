package net.daum.android.cafe.v5.di;

import androidx.fragment.app.J;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;

public final class l0 implements b {
    public final e a;

    public l0(e e0) {
        super();
        this.a = e0;
    }

    public static l0 create(e e0) {
        return new l0(e0);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public CafeNewBaseFragment get() {
        return l0.provideCafeNewBaseFragment(((J)this.a.get()));
    }

    public static CafeNewBaseFragment provideCafeNewBaseFragment(J j0) {
        return (CafeNewBaseFragment)d.checkNotNullFromProvides(k0.INSTANCE.provideCafeNewBaseFragment(j0));
    }
}

