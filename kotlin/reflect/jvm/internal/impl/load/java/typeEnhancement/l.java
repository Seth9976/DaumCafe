package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l {
    public final r a;
    public final List b;

    public l() {
        this(null, null, 3, null);
    }

    public l(r r0, List list0) {
        A.checkNotNullParameter(list0, "parametersInfo");
        super();
        this.a = r0;
        this.b = list0;
    }

    public l(r r0, List list0, int v, s s0) {
        if((v & 1) != 0) {
            r0 = null;
        }
        if((v & 2) != 0) {
            list0 = h0.emptyList();
        }
        this(r0, list0);
    }

    public final List getParametersInfo() {
        return this.b;
    }

    public final r getReturnTypeInfo() {
        return this.a;
    }
}

