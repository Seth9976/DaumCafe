package b0;

import A6.a;
import android.text.StaticLayout.Builder;
import android.text.StaticLayout;

public final class y {
    public static final y INSTANCE;

    static {
        y.INSTANCE = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final boolean isFallbackLineSpacingEnabled(StaticLayout staticLayout0) {
        return a.A(staticLayout0);
    }

    public static final void setLineBreakConfig(StaticLayout.Builder staticLayout$Builder0, int v, int v1) {
        a.x(staticLayout$Builder0, a.j(a.C(a.i(a.h(), v), v1)));
    }
}

