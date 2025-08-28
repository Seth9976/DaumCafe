package net.daum.android.cafe.activity.notice;

import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j {
    public j(s s0) {
        super();
    }

    public final MyNoticeCafeActionSubTab get(int v, MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0) {
        A.checkNotNullParameter(myNoticeCafeActionSubTab0, "defaultValue");
        a a0 = MyNoticeCafeActionSubTab.getEntries();
        return v >= 0 && v < a0.size() ? a0.get(v) : myNoticeCafeActionSubTab0;
    }

    public static MyNoticeCafeActionSubTab get$default(j j0, int v, MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            myNoticeCafeActionSubTab0 = MyNoticeCafeActionSubTab.Action;
        }
        return j0.get(v, myNoticeCafeActionSubTab0);
    }
}

