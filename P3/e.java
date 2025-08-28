package p3;

import com.google.android.datatransport.runtime.dagger.internal.b;

public final class e implements b {
    public e() {
        super();
    }

    public static e create() {
        return d.a;
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public a get() {
        return e.uptimeClock();
    }

    public static a uptimeClock() {
        return (a)com.google.android.datatransport.runtime.dagger.internal.e.checkNotNull(new f(), "Cannot return null from a non-@Nullable @Provides method");
    }
}

