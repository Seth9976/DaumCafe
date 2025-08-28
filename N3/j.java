package n3;

import com.google.android.datatransport.runtime.dagger.internal.b;

public final class j implements b {
    public j() {
        super();
    }

    public static j create() {
        return i.a;
    }

    public Integer get() {
        return j.schemaVersion();
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static int schemaVersion() {
        return v.e;
    }
}

