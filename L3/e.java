package l3;

import I7.a;
import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.b;
import m3.i;
import m3.r;
import n3.d;

public final class e implements b {
    public final a a;
    public final a b;
    public final a c;
    public final a d;

    public e(a a0, a a1, a a2, a a3) {
        super();
        this.a = a0;
        this.b = a1;
        this.c = a2;
        this.d = a3;
    }

    public static e create(a a0, a a1, a a2, a a3) {
        return new e(a0, a1, a2, a3);
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public r get() {
        return e.workScheduler(((Context)this.a.get()), ((d)this.b.get()), ((i)this.c.get()), ((p3.a)this.d.get()));
    }

    public static r workScheduler(Context context0, d d0, i i0, p3.a a0) {
        return (r)com.google.android.datatransport.runtime.dagger.internal.e.checkNotNull(new m3.e(context0, d0, i0), "Cannot return null from a non-@Nullable @Provides method");
    }
}

