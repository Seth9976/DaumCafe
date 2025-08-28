package net.daum.android.cafe.v5.di;

import android.app.Activity;
import dagger.internal.b;
import dagger.internal.d;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;

public final class e implements b {
    public final dagger.internal.e a;
    public final dagger.internal.e b;

    public e(dagger.internal.e e0, dagger.internal.e e1) {
        super();
        this.a = e0;
        this.b = e1;
    }

    public static e create(dagger.internal.e e0, dagger.internal.e e1) {
        return new e(e0, e1);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public y get() {
        return e.provideOcafeUserStatusEventCollector(((Activity)this.a.get()), ((OcafeUserStatusController)this.b.get()));
    }

    public static y provideOcafeUserStatusEventCollector(Activity activity0, OcafeUserStatusController ocafeUserStatusController0) {
        return (y)d.checkNotNullFromProvides(a.INSTANCE.provideOcafeUserStatusEventCollector(activity0, ocafeUserStatusController0));
    }
}

