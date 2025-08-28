package androidx.compose.material3;

import G.G;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.material3.internal.Q;
import androidx.compose.runtime.o;

public final class z1 {
    public static final int $stable;
    public static final z1 INSTANCE;

    static {
        z1.INSTANCE = new z1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final long getContainerColor(o o0, int v) {
        return I.getValue(G.INSTANCE.getContainerColor(), o0, 6);
    }

    public final p1 getWindowInsets(o o0, int v) {
        p1 p10 = Q.getSystemBarsForVisualComponents(p1.Companion, o0, 6);
        int v1 = v1.Companion.getStart-JoeWqyM();
        return t1.only-bOOhFvg(p10, v1.plus-gK_yJZ4(v1.Companion.getVertical-JoeWqyM(), v1));
    }
}

