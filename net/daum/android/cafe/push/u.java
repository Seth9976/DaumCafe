package net.daum.android.cafe.push;

import android.content.Context;
import j7.b;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.F;

public final class u {
    public u(s s0) {
        super();
    }

    public final PushMessageHandler resolve(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return ((F)(((v)b.fromApplication(context0, v.class)))).getPushMessageHandler();
    }
}

