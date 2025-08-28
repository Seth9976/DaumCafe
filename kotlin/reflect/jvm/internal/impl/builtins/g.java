package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.storage.v;

public final class g extends n {
    public static final f Companion;
    public static final g e;

    static {
        g.Companion = new f(null);
        g.e = new g(false, 1, null);
    }

    public g() {
        this(false, 1, null);
    }

    public g(boolean z) {
        super(new v("DefaultBuiltIns"));
        if(z) {
            this.c(false);
        }
    }

    public g(boolean z, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        this(z);
    }

    public static final g access$getInstance$cp() {
        return g.e;
    }
}

