package androidx.glance.text;

import androidx.compose.ui.graphics.b0;
import f1.a;
import f1.c;

public final class l {
    public static final int $stable;
    public static final l INSTANCE;
    public static final a a;
    public static final m b;

    static {
        l.INSTANCE = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        a a0 = c.ColorProvider-8_81llA(b0.Companion.getBlack-0d7_KjU());
        l.a = a0;
        l.b = new m(a0, null, null, null, null, null, null, 0x7E, null);
        l.$stable = 8;
    }

    public final a getDefaultTextColor() {
        return l.a;
    }

    public final m getDefaultTextStyle() {
        return l.b;
    }
}

