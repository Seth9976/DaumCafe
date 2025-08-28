package androidx.compose.material3;

import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.material3.internal.Q;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.o;

public final class y0 {
    public static final int $stable;
    public static final y0 INSTANCE;

    static {
        y0.INSTANCE = new y0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int getArrangement-Ebr7WPU() {
        return o1.Companion.getEqualWeight-Ebr7WPU();
    }

    public final long getContainerColor(o o0, int v) {
        return I.getValue(ColorSchemeKeyTokens.SurfaceContainer, o0, 6);
    }

    public final long getContentColor(o o0, int v) {
        return I.getValue(ColorSchemeKeyTokens.OnSurfaceVariant, o0, 6);
    }

    public final p1 getWindowInsets(o o0, int v) {
        p1 p10 = Q.getSystemBarsForVisualComponents(p1.Companion, o0, 6);
        int v1 = v1.Companion.getBottom-JoeWqyM();
        return t1.only-bOOhFvg(p10, v1.plus-gK_yJZ4(v1.Companion.getHorizontal-JoeWqyM(), v1));
    }
}

