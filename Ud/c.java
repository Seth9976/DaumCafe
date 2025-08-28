package ud;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;

public final class c {
    public static final int $stable;
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final a getColors(o o0, int v) {
        return a.INSTANCE;
    }

    public final d getTypography(o o0, int v) {
        return (d)((s)o0).consume(k.getLocalCafeTypography());
    }
}

