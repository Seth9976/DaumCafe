package m3;

import I7.a;
import com.google.android.datatransport.runtime.dagger.internal.b;
import java.util.concurrent.Executor;
import n3.d;

public final class q implements b {
    public final a a;
    public final a b;
    public final a c;
    public final a d;

    public q(a a0, a a1, a a2, a a3) {
        super();
        this.a = a0;
        this.b = a1;
        this.c = a2;
        this.d = a3;
    }

    public static q create(a a0, a a1, a a2, a a3) {
        return new q(a0, a1, a2, a3);
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public p get() {
        return q.newInstance(((Executor)this.a.get()), ((d)this.b.get()), ((r)this.c.get()), ((o3.b)this.d.get()));
    }

    public static p newInstance(Executor executor0, d d0, r r0, o3.b b0) {
        return new p(executor0, d0, r0, b0);
    }
}

