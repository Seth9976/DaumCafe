package androidx.compose.material3.internal;

import androidx.compose.foundation.MutatorMutex;

public final class j {
    public static final int $stable = 0;
    public static final j INSTANCE = null;
    public static final long TooltipDuration = 1500L;
    public static final MutatorMutex a;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j.a = new MutatorMutex();
    }

    public final MutatorMutex getGlobalMutatorMutex() {
        return j.a;
    }
}

