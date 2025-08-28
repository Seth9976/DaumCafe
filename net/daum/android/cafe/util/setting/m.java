package net.daum.android.cafe.util.setting;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class m {
    public m(s s0) {
        super();
    }

    public final MyCafeTab get(int v) {
        return MyCafeTab.values()[v];
    }

    public final MyCafeTab valueOfOrDefault(String s, MyCafeTab myCafeTab0) {
        A.checkNotNullParameter(s, "value");
        A.checkNotNullParameter(myCafeTab0, "default");
        try {
            return MyCafeTab.valueOf(s);
        }
        catch(Exception unused_ex) {
            return myCafeTab0;
        }
    }
}

