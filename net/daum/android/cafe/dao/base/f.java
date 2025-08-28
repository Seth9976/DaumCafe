package net.daum.android.cafe.dao.base;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public final TableServerType get(int v) {
        return TableServerType.values()[v];
    }

    public final TableServerType valueOfOrDefault(String s, TableServerType tableServerType0) {
        A.checkNotNullParameter(s, "value");
        A.checkNotNullParameter(tableServerType0, "default");
        try {
            return TableServerType.valueOf(s);
        }
        catch(Exception unused_ex) {
            return tableServerType0;
        }
    }
}

