package kotlin.reflect.jvm.internal.impl.util;

import kotlin.collections.b;
import kotlin.jvm.internal.A;

public final class f extends b {
    public int d;
    public final g e;

    public f(g g0) {
        this.e = g0;
        super();
        this.d = -1;
    }

    @Override  // kotlin.collections.b
    public final void a() {
        g g0;
        do {
            int v = this.d + 1;
            this.d = v;
            g0 = this.e;
        }
        while(v < g.access$getData$p(g0).length && g.access$getData$p(g0)[this.d] == null);
        if(this.d >= g.access$getData$p(g0).length) {
            this.b = 2;
            return;
        }
        Object object0 = g.access$getData$p(g0)[this.d];
        A.checkNotNull(object0, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
        this.c = object0;
        this.b = 1;
    }
}

