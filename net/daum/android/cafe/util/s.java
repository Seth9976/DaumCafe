package net.daum.android.cafe.util;

import java.util.Date;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.android.cafe.util.setting.DataStoreManager;

public final class S {
    public static final int $stable = 0;
    public static final String CLOSE_EVENT_FOREVER = "closeEventToday";
    public static final String CLOSE_EVENT_TODAY = "closeEventToday";
    public static final Q Companion;
    public static final w0 a;

    static {
        S.Companion = new Q(null);
        S.a = new w0("yyyyMMdd");
    }

    public S(s s0) {
        super();
    }

    public static final S getInstance() {
        return S.Companion.getInstance();
    }

    public final boolean isEventOpenAllowed(String s) {
        if(s != null && !T.isBlank(s) && !A.areEqual(DataStoreManager.getStringSync("closeEventToday", ""), s)) {
            String s1 = DataStoreManager.getStringSync("closeEventToday", "");
            Date date0 = new Date();
            String s2 = S.a.formatKST(date0);
            A.checkNotNullExpressionValue(s2, "formatKST(...)");
            return !A.areEqual(s1, s + s2);
        }
        return false;
    }

    public final void putCloseEventForever(String s) {
        if(z.isEmpty(s)) {
            return;
        }
        A.checkNotNull(s);
        DataStoreManager.putSync("closeEventToday", s);
    }

    public final void putCloseEventToday(String s) {
        if(z.isEmpty(s)) {
            return;
        }
        Date date0 = new Date();
        String s1 = S.a.formatKST(date0);
        A.checkNotNullExpressionValue(s1, "formatKST(...)");
        DataStoreManager.putSync("closeEventToday", s + s1);
    }
}

