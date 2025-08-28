package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;
import net.daum.android.cafe.activity.cafe.apply.event.c;

public final class x0 implements b {
    public final w0 a;

    public x0(w0 w00) {
        super();
        this.a = w00;
    }

    public static x0 create(w0 w00) {
        return new x0(w00);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public c get() {
        return x0.provideApplyEventBus(this.a);
    }

    public static c provideApplyEventBus(w0 w00) {
        return (c)d.checkNotNullFromProvides(w00.provideApplyEventBus());
    }
}

