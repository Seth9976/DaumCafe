package n3;

import com.google.android.datatransport.runtime.dagger.internal.b;
import com.google.android.datatransport.runtime.dagger.internal.e;

public final class g implements b {
    public g() {
        super();
    }

    public static g create() {
        return f.a;
    }

    public static String dbName() {
        return (String)e.checkNotNull("com.google.android.datatransport.events", "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public String get() {
        return g.dbName();
    }
}

