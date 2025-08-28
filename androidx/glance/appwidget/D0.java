package androidx.glance.appwidget;

import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import f1.a;
import f1.c;

public final class d0 {
    public static final int $stable;
    public static final d0 INSTANCE;
    public static final a a;
    public static final a b;

    static {
        d0.INSTANCE = new d0();  // 初始化器: Ljava/lang/Object;-><init>()V
        long v = e0.Color(0xFF6200EEL);
        d0.a = c.ColorProvider-8_81llA(v);
        d0.b = c.ColorProvider-8_81llA(b0.copy-wmQWz5c$default(v, 0.24f, 0.0f, 0.0f, 0.0f, 14, null));
        d0.$stable = 8;
    }

    public final a getBackgroundColorProvider() {
        return d0.b;
    }

    public final a getIndicatorColorProvider() {
        return d0.a;
    }
}

