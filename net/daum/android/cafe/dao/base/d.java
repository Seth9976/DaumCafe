package net.daum.android.cafe.dao.base;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final CafeServerType get(int v) {
        return CafeServerType.values()[v];
    }

    public final CafeServerType valueOfOrDefault(String s, CafeServerType cafeServerType0) {
        A.checkNotNullParameter(s, "value");
        A.checkNotNullParameter(cafeServerType0, "default");
        try {
            return CafeServerType.valueOf(s);
        }
        catch(Exception unused_ex) {
            return cafeServerType0;
        }
    }
}

