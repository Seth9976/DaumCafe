package androidx.compose.material3;

import G.E;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import kotlin.f;

public final class r1 {
    public static final int $stable;
    public static final r1 INSTANCE;

    static {
        r1.INSTANCE = new r1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final q1 colors(o o0, int v) {
        return this.getDefaultNavigationBarItemColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final q1 colors-69fazGs(long v, long v1, long v2, long v3, long v4, long v5, long v6, o o0, int v7, int v8) {
        long v9 = (v8 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v10 = (v8 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v11 = (v8 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v12 = (v8 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        long v13 = (v8 & 16) == 0 ? v4 : b0.Companion.getUnspecified-0d7_KjU();
        long v14 = (v8 & 0x20) == 0 ? v5 : b0.Companion.getUnspecified-0d7_KjU();
        if((v8 & 0x40) != 0) {
            long v15 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultNavigationBarItemColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-4JmcsL4(v9, v10, v11, v12, v13, v14, v15);
        }
        return this.getDefaultNavigationBarItemColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-4JmcsL4(v9, v10, v11, v12, v13, v14, v6);
    }

    @f
    public final q1 colors-zjMxDiM(long v, long v1, long v2, long v3, long v4, o o0, int v5, int v6) {
        long v7 = (v6 & 1) == 0 ? v : I.getValue(E.INSTANCE.getActiveIconColor(), o0, 6);
        long v8 = (v6 & 2) == 0 ? v1 : I.getValue(E.INSTANCE.getActiveLabelTextColor(), o0, 6);
        long v9 = (v6 & 4) == 0 ? v2 : I.getValue(E.INSTANCE.getActiveIndicatorColor(), o0, 6);
        long v10 = (v6 & 8) == 0 ? v3 : I.getValue(E.INSTANCE.getInactiveIconColor(), o0, 6);
        if((v6 & 16) != 0) {
            long v11 = I.getValue(E.INSTANCE.getInactiveLabelTextColor(), o0, 6);
            return new q1(v7, v8, v9, v10, v11, b0.copy-wmQWz5c$default(v10, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(v11, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        }
        return new q1(v7, v8, v9, v10, v4, b0.copy-wmQWz5c$default(v10, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(v4, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    public final q1 getDefaultNavigationBarItemColors$material3_release(G g0) {
        q1 q10 = g0.getDefaultNavigationBarItemColorsCached$material3_release();
        if(q10 == null) {
            q10 = new q1(I.fromToken(g0, E.INSTANCE.getActiveIconColor()), I.fromToken(g0, E.INSTANCE.getActiveLabelTextColor()), I.fromToken(g0, E.INSTANCE.getActiveIndicatorColor()), I.fromToken(g0, E.INSTANCE.getInactiveIconColor()), I.fromToken(g0, E.INSTANCE.getInactiveLabelTextColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, E.INSTANCE.getInactiveIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, E.INSTANCE.getInactiveLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultNavigationBarItemColorsCached$material3_release(q10);
        }
        return q10;
    }
}

