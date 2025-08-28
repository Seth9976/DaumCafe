package net.daum.android.cafe.db;

import java.util.ArrayList;
import java.util.List;
import jeb.synthetic.TWR;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.login.LoginFacade;

public final class h {
    public static final int $stable;
    public static final h INSTANCE;
    public static final g a;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        h.a = g.getInstance();
        h.$stable = 8;
    }

    public final List getRecentKeywords() {
        List list1;
        List list0;
        g g0;
        try {
            g0 = h.a;
            list0 = h0.emptyList();
            g0.open();
            list1 = k.getRecentSearchHistoryList(g0.getDatabase());
            A.checkNotNullExpressionValue(list1, "getRecentSearchHistoryList(...)");
        }
        catch(Exception unused_ex) {
            g0.close();
            return list0;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(g0, throwable0);
            throw throwable0;
        }
        g0.close();
        return list1;
    }

    public final List getRecentSearchHistory() {
        List list1;
        g g0 = h.a;
        List list0 = new ArrayList();
        try {
            g0.open();
            list1 = l.getRecentSearchHistoryList(g0.getDatabase(), LoginFacade.INSTANCE.getUserId());
            A.checkNotNullExpressionValue(list1, "getRecentSearchHistoryList(...)");
        }
        catch(Exception unused_ex) {
            g0.close();
            return list0;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(g0, throwable0);
            throw throwable0;
        }
        g0.close();
        return list1;
    }

    public final int removeAllRecentKeywords() {
        int v;
        g g0;
        try {
            g0 = h.a;
            g0.open();
            v = k.deleteRecentSearchHistoryAll(g0.getDatabase());
        }
        catch(Exception unused_ex) {
            g0.close();
            return 0;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(g0, throwable0);
            throw throwable0;
        }
        g0.close();
        return v;
    }

    public final int removeAllSearchHistoryByUserId(String s) {
        int v;
        g g0 = h.a;
        A.checkNotNullParameter(s, "userId");
        try {
            g0.open();
            v = l.deleteRecentSearchHistoryAll(g0.getDatabase(), s);
        }
        catch(Exception unused_ex) {
            g0.close();
            return 0;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(g0, throwable0);
            throw throwable0;
        }
        g0.close();
        return v;
    }
}

