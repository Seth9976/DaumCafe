package l3;

import I7.a;
import com.google.android.datatransport.runtime.dagger.internal.b;
import com.google.android.datatransport.runtime.dagger.internal.e;
import m3.i;

public final class d implements b {
    public final a a;

    public d(a a0) {
        super();
        this.a = a0;
    }

    public static i config(p3.a a0) {
        return (i)e.checkNotNull(i.getDefault(a0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static d create(a a0) {
        return new d(a0);
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public i get() {
        return d.config(((p3.a)this.a.get()));
    }
}

