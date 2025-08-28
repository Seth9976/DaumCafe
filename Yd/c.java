package yd;

import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.push.NotiData;

public final class c {
    public static final int $stable = 8;
    public static final c INSTANCE;
    public static l a;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void notifyReceived(NotiData notiData0) {
        A.checkNotNullParameter(notiData0, "notiData");
        l l0 = c.a;
        if(l0 != null) {
            l0.invoke(notiData0);
        }
    }

    public final void register(l l0) {
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(l0, "onReceiveListener");
            c.a = l0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void unregister() {
        __monitor_enter(this);
        c.a = null;
        __monitor_exit(this);
    }
}

