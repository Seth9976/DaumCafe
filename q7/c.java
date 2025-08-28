package q7;

import android.content.Context;
import dagger.internal.b;
import dagger.internal.d;

public final class c implements b {
    public final q7.b a;

    public c(q7.b b0) {
        super();
        this.a = b0;
    }

    public static c create(q7.b b0) {
        return new c(b0);
    }

    public Context get() {
        return c.provideContext(this.a);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static Context provideContext(q7.b b0) {
        return (Context)d.checkNotNullFromProvides(b0.a);
    }
}

