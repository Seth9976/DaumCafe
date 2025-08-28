package androidx.compose.material.ripple;

import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.b0;
import kotlin.f;

public final class b implements o {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.material.ripple.o
    @f
    public long defaultColor-WaAFU9c(androidx.compose.runtime.o o0, int v) {
        ((s)o0).startReplaceGroup(2042140174);
        long v1 = b0.Companion.getBlack-0d7_KjU();
        long v2 = o.Companion.defaultRippleColor-5vOe2sY(v1, true);
        ((s)o0).endReplaceGroup();
        return v2;
    }

    @Override  // androidx.compose.material.ripple.o
    @f
    public e rippleAlpha(androidx.compose.runtime.o o0, int v) {
        ((s)o0).startReplaceGroup(0x9EDAF9E9);
        long v1 = b0.Companion.getBlack-0d7_KjU();
        e e0 = o.Companion.defaultRippleAlpha-DxMtmZc(v1, true);
        ((s)o0).endReplaceGroup();
        return e0;
    }
}

