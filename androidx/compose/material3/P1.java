package androidx.compose.material3;

import G.E;
import G.l;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.material3.internal.Q;
import androidx.compose.runtime.o;

public final class p1 {
    public static final int $stable;
    public static final p1 INSTANCE;
    public static final float a;

    static {
        p1.INSTANCE = new p1();  // 初始化器: Ljava/lang/Object;-><init>()V
        p1.a = l.INSTANCE.getLevel0-D9Ej5fM();
    }

    public final long getContainerColor(o o0, int v) {
        return I.getValue(E.INSTANCE.getContainerColor(), o0, 6);
    }

    public final float getElevation-D9Ej5fM() {
        return p1.a;
    }

    public final androidx.compose.foundation.layout.p1 getWindowInsets(o o0, int v) {
        androidx.compose.foundation.layout.p1 p10 = Q.getSystemBarsForVisualComponents(androidx.compose.foundation.layout.p1.Companion, o0, 6);
        int v1 = v1.Companion.getBottom-JoeWqyM();
        return t1.only-bOOhFvg(p10, v1.plus-gK_yJZ4(v1.Companion.getHorizontal-JoeWqyM(), v1));
    }
}

