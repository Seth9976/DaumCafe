package n9;

import android.content.Context;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.activity.cafe.CafeActivity;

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

    public CafeActivity get() {
        return b.provideCafeActivity(((Context)this.a.get()));
    }

    public static CafeActivity provideCafeActivity(Context context0) {
        return (CafeActivity)d.checkNotNullFromProvides(a.INSTANCE.provideCafeActivity(context0));
    }
}

