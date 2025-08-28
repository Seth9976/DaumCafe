package Tc;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k {
    public k(s s0) {
        super();
    }

    public final l from(List list0, v v0) {
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(v0, "loadState");
        return new l(list0, v0);
    }

    public static l from$default(k k0, List list0, v v0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v0 = u.INSTANCE;
        }
        return k0.from(list0, v0);
    }
}

