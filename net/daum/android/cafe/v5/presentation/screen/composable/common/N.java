package net.daum.android.cafe.v5.presentation.screen.composable.common;

import androidx.compose.material3.Z;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.b0;
import ud.c;

public final class n {
    public static final int $stable;
    public static final n INSTANCE;

    static {
        n.INSTANCE = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final androidx.compose.material3.n buttonColors-ro_MJ88(long v, long v1, long v2, long v3, o o0, int v4, int v5) {
        long v6 = (v5 & 1) == 0 ? v : c.INSTANCE.getColors(o0, 6).getTabbarSubBg(o0, 0);
        long v7 = (v5 & 2) == 0 ? v1 : ((b0)((s)o0).consume(Z.getLocalContentColor())).unbox-impl();
        long v8 = (v5 & 4) == 0 ? v2 : c.INSTANCE.getColors(o0, 6).getTabbarSubBg(o0, 0);
        if((v5 & 8) != 0) {
            long v9 = c.INSTANCE.getColors(o0, 6).getType5Disable(o0, 0);
            return x.INSTANCE.buttonColors-ro_MJ88(v6, v7, v8, v9, o0, v4 & 14 | 0x6000 | v4 & 0x70 | v4 & 0x380 | v4 & 0x1C00, 0);
        }
        return x.INSTANCE.buttonColors-ro_MJ88(v6, v7, v8, v3, o0, v4 & 14 | 0x6000 | v4 & 0x70 | v4 & 0x380 | v4 & 0x1C00, 0);
    }
}

