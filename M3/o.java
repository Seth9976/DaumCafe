package m3;

import I7.a;
import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.b;
import g3.f;
import java.util.concurrent.Executor;
import n3.c;
import n3.d;

public final class o implements b {
    public final a a;
    public final a b;
    public final a c;
    public final a d;
    public final a e;
    public final a f;
    public final a g;
    public final a h;
    public final a i;

    public o(a a0, a a1, a a2, a a3, a a4, a a5, a a6, a a7, a a8) {
        super();
        this.a = a0;
        this.b = a1;
        this.c = a2;
        this.d = a3;
        this.e = a4;
        this.f = a5;
        this.g = a6;
        this.h = a7;
        this.i = a8;
    }

    public static o create(a a0, a a1, a a2, a a3, a a4, a a5, a a6, a a7, a a8) {
        return new o(a0, a1, a2, a3, a4, a5, a6, a7, a8);
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public n get() {
        return o.newInstance(((Context)this.a.get()), ((f)this.b.get()), ((d)this.c.get()), ((r)this.d.get()), ((Executor)this.e.get()), ((o3.b)this.f.get()), ((p3.a)this.g.get()), ((p3.a)this.h.get()), ((c)this.i.get()));
    }

    public static n newInstance(Context context0, f f0, d d0, r r0, Executor executor0, o3.b b0, p3.a a0, p3.a a1, c c0) {
        return new n(context0, f0, d0, r0, executor0, b0, a0, a1, c0);
    }
}

