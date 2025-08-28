package androidx.lifecycle;

import java.time.Duration;
import kotlin.jvm.internal.A;

public final class c {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final long toMillis(Duration duration0) {
        A.checkNotNullParameter(duration0, "timeout");
        return duration0.toMillis();
    }
}

