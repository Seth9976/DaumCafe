package l3;

import I7.a;
import g3.f;
import java.util.concurrent.Executor;
import m3.r;
import n3.d;

public final class b implements com.google.android.datatransport.runtime.dagger.internal.b {
    public final a a;
    public final a b;
    public final a c;
    public final a d;
    public final a e;

    public b(a a0, a a1, a a2, a a3, a a4) {
        super();
        this.a = a0;
        this.b = a1;
        this.c = a2;
        this.d = a3;
        this.e = a4;
    }

    public static b create(a a0, a a1, a a2, a a3, a a4) {
        return new b(a0, a1, a2, a3, a4);
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public l3.a get() {
        return b.newInstance(((Executor)this.a.get()), ((f)this.b.get()), ((r)this.c.get()), ((d)this.d.get()), ((o3.b)this.e.get()));
    }

    public static l3.a newInstance(Executor executor0, f f0, r r0, d d0, o3.b b0) {
        return new l3.a(executor0, f0, r0, d0, b0);
    }
}

