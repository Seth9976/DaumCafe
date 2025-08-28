package n3;

import com.google.android.datatransport.runtime.dagger.internal.b;

public final class l implements b {
    public l() {
        super();
    }

    public static l create() {
        return k.a;
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public e get() {
        return l.storeConfig();
    }

    public static e storeConfig() {
        return (e)com.google.android.datatransport.runtime.dagger.internal.e.checkNotNull(e.a, "Cannot return null from a non-@Nullable @Provides method");
    }
}

