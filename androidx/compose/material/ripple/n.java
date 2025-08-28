package androidx.compose.material.ripple;

import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import kotlin.f;

public final class n {
    public static final n a;

    static {
        n.a = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @f
    public final e defaultRippleAlpha-DxMtmZc(long v, boolean z) {
        if(z) {
            return ((double)e0.luminance-8_81llA(v)) > 0.5 ? p.access$getLightThemeHighContrastRippleAlpha$p() : p.access$getLightThemeLowContrastRippleAlpha$p();
        }
        return p.access$getDarkThemeRippleAlpha$p();
    }

    @f
    public final long defaultRippleColor-5vOe2sY(long v, boolean z) {
        return z || ((double)e0.luminance-8_81llA(v)) >= 0.5 ? v : b0.Companion.getWhite-0d7_KjU();
    }
}

