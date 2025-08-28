package net.daum.android.cafe.push;

import net.daum.android.cafe.model.push.NotiData;

public final class t {
    public static final int $stable;
    public static final t INSTANCE;

    static {
        t.INSTANCE = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final s check(NotiData notiData0) {
        if(notiData0 == null) {
            return p.INSTANCE;
        }
        return !notiData0.type().isPushEnabled() ? new q(notiData0.type()) : r.INSTANCE;
    }
}

