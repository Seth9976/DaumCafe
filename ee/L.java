package ee;

import kotlin.jvm.internal.A;

public abstract class l {
    public static final k Companion;
    public static final l REFUSE_INCOMING_STREAMS;

    static {
        l.Companion = new k(null);
        l.REFUSE_INCOMING_STREAMS = new j();  // 初始化器: Lee/l;-><init>()V
    }

    public l() {
        super();
    }

    public void onSettings(z z0, U u0) {
        A.checkNotNullParameter(z0, "connection");
        A.checkNotNullParameter(u0, "settings");
    }

    public abstract void onStream(K arg1);
}

