package me.saket.telephoto.zoomable.internal;

import androidx.compose.foundation.MutatePriority;

public final class h {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final MutatePriority getFlingAnimation() {
        return MutatePriority.Default;
    }
}

