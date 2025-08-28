package g9;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.cafe.apply.ApplyDetailFragment;
import net.daum.android.cafe.activity.cafe.apply.event.c;

public final class i implements b {
    public final e b;

    public i(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new i(e0);
    }

    public static void injectApplyEventBus(ApplyDetailFragment applyDetailFragment0, c c0) {
        applyDetailFragment0.applyEventBus = c0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((ApplyDetailFragment)object0));
    }

    public void injectMembers(ApplyDetailFragment applyDetailFragment0) {
        i.injectApplyEventBus(applyDetailFragment0, ((c)this.b.get()));
    }
}

