package Tc;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class m {
    public m(s s0) {
        super();
    }

    public final n from(List list0, v v0, v v1) {
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(v0, "refresh");
        A.checkNotNullParameter(v1, "page");
        return new n(list0, new w(false, v0, v1));
    }

    public static n from$default(m m0, List list0, v v0, v v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v0 = u.INSTANCE;
        }
        if((v2 & 4) != 0) {
            v1 = Tc.s.INSTANCE;
        }
        return m0.from(list0, v0, v1);
    }
}

