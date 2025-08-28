package e8;

import j8.b;
import j8.i;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public final g create(Class class0) {
        A.checkNotNullParameter(class0, "klass");
        i i0 = new i();
        c.INSTANCE.loadClassAnnotations(class0, i0);
        b b0 = i0.createHeaderWithDefaultMetadataVersion();
        return b0 == null ? null : new g(class0, b0, null);
    }
}

