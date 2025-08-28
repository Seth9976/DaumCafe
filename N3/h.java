package n3;

import I7.a;
import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.b;
import com.google.android.datatransport.runtime.dagger.internal.e;

public final class h implements b {
    public final a a;

    public h(a a0) {
        super();
        this.a = a0;
    }

    public static h create(a a0) {
        return new h(a0);
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public String get() {
        return h.packageName(((Context)this.a.get()));
    }

    public static String packageName(Context context0) {
        return (String)e.checkNotNull(context0.getPackageName(), "Cannot return null from a non-@Nullable @Provides method");
    }
}

