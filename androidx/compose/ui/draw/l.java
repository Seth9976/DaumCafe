package androidx.compose.ui.draw;

import O.r;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import g0.g;

public final class l implements d {
    public static final l INSTANCE;
    public static final long b;
    public static final LayoutDirection c;
    public static final e d;

    static {
        l.INSTANCE = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        l.b = r.Companion.getUnspecified-NH-jbRc();
        l.c = LayoutDirection.Ltr;
        l.d = g.Density(1.0f, 1.0f);
    }

    @Override  // androidx.compose.ui.draw.d
    public e getDensity() {
        return l.d;
    }

    @Override  // androidx.compose.ui.draw.d
    public LayoutDirection getLayoutDirection() {
        return l.c;
    }

    @Override  // androidx.compose.ui.draw.d
    public long getSize-NH-jbRc() {
        return l.b;
    }
}

