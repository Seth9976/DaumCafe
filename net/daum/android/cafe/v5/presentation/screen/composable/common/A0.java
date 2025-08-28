package net.daum.android.cafe.v5.presentation.screen.composable.common;

import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t1;
import androidx.compose.runtime.o;
import ud.c;

public final class a0 {
    public static final int $stable;
    public static final a0 INSTANCE;

    static {
        a0.INSTANCE = new a0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final long getContainerColor(o o0, int v) {
        return c.INSTANCE.getColors(o0, 6).getTabbarMain(o0, 0);
    }

    public final p1 getWindowInsets() {
        return t1.WindowInsets-a9UjIt4$default(14.0f, 0.0f, 14.0f, 0.0f, 10, null);
    }
}

