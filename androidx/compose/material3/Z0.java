package androidx.compose.material3;

import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;

public final class z0 {
    public static final int $stable;
    public static final z0 INSTANCE;

    static {
        z0.INSTANCE = new z0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final w1 colors(o o0, int v) {
        return this.getDefaultExpressiveNavigationBarItemColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final w1 getDefaultExpressiveNavigationBarItemColors$material3_release(G g0) {
        w1 w10 = g0.getDefaultExpressiveNavigationBarItemColorsCached$material3_release();
        if(w10 == null) {
            w10 = new w1(I.fromToken(g0, ExpressiveNavigationBarKt.d), I.fromToken(g0, ExpressiveNavigationBarKt.e), I.fromToken(g0, ExpressiveNavigationBarKt.f), I.fromToken(g0, ExpressiveNavigationBarKt.g), I.fromToken(g0, ExpressiveNavigationBarKt.h), b0.copy-wmQWz5c$default(I.fromToken(g0, ExpressiveNavigationBarKt.g), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, ExpressiveNavigationBarKt.h), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultExpressiveNavigationBarItemColorsCached$material3_release(w10);
        }
        return w10;
    }
}

