package net.daum.android.cafe.v5.presentation.screen.composable.common;

import Z.h;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.r;
import androidx.compose.foundation.s;
import net.daum.android.cafe.R0;
import ud.c;

public final class o {
    public static final int $stable;
    public static final o INSTANCE;
    public static final float a;

    static {
        o.INSTANCE = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        o.a = 4.0f;
    }

    public final O0 getContentPadding(androidx.compose.runtime.o o0, int v) {
        return PaddingKt.PaddingValues-YgX7TsA$default(h.dimensionResource(R0.tab_bar_horizontal_padding, o0, 0), 0.0f, 2, null);
    }

    public final float getElevation-D9Ej5fM() {
        return o.a;
    }

    public final r getTopBorder(androidx.compose.runtime.o o0, int v) {
        return s.BorderStroke-cXLIe8U(0.5f, c.INSTANCE.getColors(o0, 6).getLine2(o0, 0));
    }
}

