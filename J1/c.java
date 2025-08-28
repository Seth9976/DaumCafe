package j1;

import I7.a;
import dagger.internal.b;
import dagger.internal.d;
import java.util.Map;

public final class c implements b {
    public final a a;

    public c(a a0) {
        super();
        this.a = a0;
    }

    public static c create(a a0) {
        return new c(a0);
    }

    public j1.a get() {
        return c.provideFactory(((Map)this.a.get()));
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static j1.a provideFactory(Map map0) {
        return (j1.a)d.checkNotNullFromProvides(new j1.a(map0));
    }
}

