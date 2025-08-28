package net.daum.android.cafe.external.retrofit;

import kotlin.jvm.internal.s;

public final class j {
    public j(s s0) {
        super();
    }

    // 去混淆评级： 低(20)
    public final LoginStatus from(boolean z) {
        return z ? LoginStatus.NEED_LOGIN : LoginStatus.NOT_NEED_LOGIN;
    }
}

