package net.daum.android.cafe.activity.notice;

import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k {
    public k(s s0) {
        super();
    }

    public final MyNoticeChatSubTab get(int v, MyNoticeChatSubTab myNoticeChatSubTab0) {
        A.checkNotNullParameter(myNoticeChatSubTab0, "defaultValue");
        a a0 = MyNoticeChatSubTab.getEntries();
        return v >= 0 && v < a0.size() ? a0.get(v) : myNoticeChatSubTab0;
    }

    public static MyNoticeChatSubTab get$default(k k0, int v, MyNoticeChatSubTab myNoticeChatSubTab0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            myNoticeChatSubTab0 = MyNoticeChatSubTab.Chat;
        }
        return k0.get(v, myNoticeChatSubTab0);
    }
}

