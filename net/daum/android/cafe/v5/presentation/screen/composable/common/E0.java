package net.daum.android.cafe.v5.presentation.screen.composable.common;

import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.o;

public final class e0 {
    public static final int $stable;
    public static final e0 INSTANCE;
    public static final float a;

    static {
        e0.INSTANCE = new e0();  // 初始化器: Ljava/lang/Object;-><init>()V
        e0.a = 4.0f;
    }

    public final O0 contentPadding-ixp7dh8(float f, float f1, o o0, int v, int v1) {
        float f2 = (v1 & 1) == 0 ? f : e0.a;
        return (v1 & 2) == 0 ? PaddingKt.PaddingValues-a9UjIt4$default(f2, 0.0f, f1, 0.0f, 10, null) : PaddingKt.PaddingValues-a9UjIt4$default(f2, 0.0f, e0.a, 0.0f, 10, null);
    }
}

