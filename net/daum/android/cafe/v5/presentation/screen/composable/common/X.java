package net.daum.android.cafe.v5.presentation.screen.composable.common;

import androidx.compose.material3.Z;
import androidx.compose.material3.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.b0;
import ud.c;

public final class x {
    public static final int $stable;
    public static final x INSTANCE;

    static {
        x.INSTANCE = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final n buttonColors-ro_MJ88(long v, long v1, long v2, long v3, o o0, int v4, int v5) {
        long v6 = (v5 & 1) == 0 ? v : c.INSTANCE.getColors(o0, 6).getBg1White(o0, 0);
        long v7 = (v5 & 2) == 0 ? v1 : ((b0)((s)o0).consume(Z.getLocalContentColor())).unbox-impl();
        long v8 = (v5 & 4) == 0 ? v2 : c.INSTANCE.getColors(o0, 6).getBg1White(o0, 0);
        return (v5 & 8) == 0 ? new n(v6, v7, v8, v3, null) : new n(v6, v7, v8, ((b0)((s)o0).consume(Z.getLocalContentColor())).unbox-impl(), null);
    }
}

