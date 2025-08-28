package p3;

import com.google.android.datatransport.runtime.dagger.internal.b;
import com.google.android.datatransport.runtime.dagger.internal.e;

public final class c implements b {
    public c() {
        super();
    }

    public static c create() {
        return p3.b.a;
    }

    public static a eventClock() {
        return (a)e.checkNotNull(new g(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public a get() {
        return c.eventClock();
    }
}

