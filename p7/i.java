package p7;

import dagger.internal.b;
import dagger.internal.d;
import j7.a;
import o7.k;

public final class i implements b {
    public i() {
        super();
    }

    public static i create() {
        return h.a;
    }

    public a get() {
        return i.provideActivityRetainedLifecycle();
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static a provideActivityRetainedLifecycle() {
        return (a)d.checkNotNullFromProvides(new k());
    }
}

