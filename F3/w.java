package f3;

import com.google.android.datatransport.runtime.dagger.internal.b;
import com.google.android.datatransport.runtime.dagger.internal.e;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public final class w implements b {
    public w() {
        super();
    }

    public static w create() {
        return v.a;
    }

    public static Executor executor() {
        return (Executor)e.checkNotNull(new A(Executors.newSingleThreadExecutor()), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public Executor get() {
        return w.executor();
    }
}

