package n1;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f extends c {
    public f() {
        this(null, 1, null);
    }

    public f(c c0) {
        A.checkNotNullParameter(c0, "initialExtras");
        super();
        this.getMap$lifecycle_viewmodel_release().putAll(c0.getMap$lifecycle_viewmodel_release());
    }

    public f(c c0, int v, s s0) {
        if((v & 1) != 0) {
            c0 = a.INSTANCE;
        }
        this(c0);
    }

    @Override  // n1.c
    public Object get(b b0) {
        A.checkNotNullParameter(b0, "key");
        return this.getMap$lifecycle_viewmodel_release().get(b0);
    }

    public final void set(b b0, Object object0) {
        A.checkNotNullParameter(b0, "key");
        this.getMap$lifecycle_viewmodel_release().put(b0, object0);
    }
}

