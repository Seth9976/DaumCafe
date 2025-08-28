package androidx.compose.material3;

import G.F;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;

public final class u1 {
    public static final int $stable;
    public static final u1 INSTANCE;
    public static final O0 a;

    static {
        u1.INSTANCE = new u1();  // 初始化器: Ljava/lang/Object;-><init>()V
        u1.a = PaddingKt.PaddingValues-YgX7TsA$default(12.0f, 0.0f, 2, null);
    }

    public final t1 colors-oq7We08(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, o o0, int v8, int v9) {
        long v10 = (v9 & 1) == 0 ? v : I.getValue(F.INSTANCE.getActiveIndicatorColor(), o0, 6);
        long v11 = (v9 & 2) == 0 ? v1 : b0.Companion.getTransparent-0d7_KjU();
        long v12 = (v9 & 4) == 0 ? v2 : I.getValue(F.INSTANCE.getActiveIconColor(), o0, 6);
        long v13 = (v9 & 8) == 0 ? v3 : I.getValue(F.INSTANCE.getInactiveIconColor(), o0, 6);
        long v14 = (v9 & 16) == 0 ? v4 : I.getValue(F.INSTANCE.getActiveLabelTextColor(), o0, 6);
        long v15 = (v9 & 0x20) == 0 ? v5 : I.getValue(F.INSTANCE.getInactiveLabelTextColor(), o0, 6);
        long v16 = (v9 & 0x40) == 0 ? v6 : v14;
        return (v9 & 0x80) == 0 ? new m0(v12, v13, v14, v15, v10, v11, v16, v7, null) : new m0(v12, v13, v14, v15, v10, v11, v16, v15, null);
    }

    public final O0 getItemPadding() {
        return u1.a;
    }
}

