package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class v {
    public final L a;
    public final v b;

    public v(L l0, v v0) {
        A.checkNotNullParameter(l0, "type");
        super();
        this.a = l0;
        this.b = v0;
    }

    public final v getPrevious() {
        return this.b;
    }

    public final L getType() {
        return this.a;
    }
}

