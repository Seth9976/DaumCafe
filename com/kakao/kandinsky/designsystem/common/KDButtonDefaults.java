package com.kakao.kandinsky.designsystem.common;

import androidx.compose.material3.W0;
import androidx.compose.material3.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.b0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\r\u001A\u00020\n2\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\t\u001A\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000B\u0010\fJD\u0010\u0018\u001A\u00020\u00152\b\b\u0002\u0010\u000F\u001A\u00020\u000E2\b\b\u0002\u0010\u0011\u001A\u00020\u00102\b\b\u0002\u0010\u0012\u001A\u00020\u00102\b\b\u0002\u0010\u0013\u001A\u00020\u00102\b\b\u0002\u0010\u0014\u001A\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017JX\u0010\u001E\u001A\u00020\u001B2\b\b\u0002\u0010\u000F\u001A\u00020\u000E2\b\b\u0002\u0010\u0011\u001A\u00020\u00102\b\b\u0002\u0010\u0012\u001A\u00020\u00102\b\b\u0002\u0010\u0013\u001A\u00020\u00102\b\b\u0002\u0010\u0014\u001A\u00020\u00102\b\b\u0002\u0010\u0019\u001A\u00020\u00102\b\b\u0002\u0010\u001A\u001A\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001C\u0010\u001DR\u0014\u0010\u001F\u001A\u00020\u000E8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001F\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006!"}, d2 = {"Lcom/kakao/kandinsky/designsystem/common/KDButtonDefaults;", "", "<init>", "()V", "Lg0/j;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "Landroidx/compose/material3/q;", "buttonElevation-R_JCAzs", "(FFFFFLandroidx/compose/runtime/o;II)Landroidx/compose/material3/q;", "buttonElevation", "", "disableOpacity", "Landroidx/compose/ui/graphics/b0;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "Lcom/kakao/kandinsky/designsystem/common/KDButtonColors;", "buttonColors-zf8z9n0", "(FJJJJLandroidx/compose/runtime/o;II)Lcom/kakao/kandinsky/designsystem/common/KDButtonColors;", "buttonColors", "checkedContainerColor", "checkedContentColor", "Lcom/kakao/kandinsky/designsystem/common/KDToggleButtonColors;", "toggleButtonColors-dPtIKUs", "(FJJJJJJLandroidx/compose/runtime/o;II)Lcom/kakao/kandinsky/designsystem/common/KDToggleButtonColors;", "toggleButtonColors", "DISABLE_OPACITY", "F", "designsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KDButtonDefaults {
    public static final int $stable = 0;
    private static final float DISABLE_OPACITY = 0.2f;
    public static final KDButtonDefaults INSTANCE;

    static {
        KDButtonDefaults.INSTANCE = new KDButtonDefaults();
    }

    private KDButtonDefaults() {
        super();
    }

    public final KDButtonColors buttonColors-zf8z9n0(float f, long v, long v1, long v2, long v3, o o0, int v4, int v5) {
        ((s)o0).startReplaceGroup(0x36DF10E7);
        float f1 = (v5 & 1) == 0 ? f : 0.2f;
        long v6 = (v5 & 2) == 0 ? v : b0.Companion.getTransparent-0d7_KjU();
        long v7 = (v5 & 4) == 0 ? v1 : W0.INSTANCE.getColorScheme(((s)o0), W0.$stable).getSecondary-0d7_KjU();
        KDButtonColors kDButtonColors0 = new KDButtonColors(v6, v7, ((v5 & 8) == 0 ? v2 : b0.copy-wmQWz5c$default(v6, b0.getAlpha-impl(v6) * f1, 0.0f, 0.0f, 0.0f, 14, null)), ((v5 & 16) == 0 ? v3 : b0.copy-wmQWz5c$default(v7, f1 * b0.getAlpha-impl(v7), 0.0f, 0.0f, 0.0f, 14, null)), null);
        ((s)o0).endReplaceGroup();
        return kDButtonColors0;
    }

    public final q buttonElevation-R_JCAzs(float f, float f1, float f2, float f3, float f4, o o0, int v, int v1) {
        ((s)o0).startReplaceGroup(0xCAAA779C);
        q q0 = androidx.compose.material3.o.INSTANCE.buttonElevation-R_JCAzs(((v1 & 1) == 0 ? f : 0.0f), ((v1 & 2) == 0 ? f1 : 0.0f), ((v1 & 4) == 0 ? f2 : 0.0f), ((v1 & 8) == 0 ? f3 : 0.0f), ((v1 & 16) == 0 ? f4 : 0.0f), ((s)o0), v & 0xFFFE | androidx.compose.material3.o.$stable << 15, 0);
        ((s)o0).endReplaceGroup();
        return q0;
    }

    public final KDToggleButtonColors toggleButtonColors-dPtIKUs(float f, long v, long v1, long v2, long v3, long v4, long v5, o o0, int v6, int v7) {
        ((s)o0).startReplaceGroup(0x56E6CF39);
        float f1 = (v7 & 1) == 0 ? f : 0.2f;
        long v8 = (v7 & 2) == 0 ? v : b0.Companion.getTransparent-0d7_KjU();
        long v9 = (v7 & 4) == 0 ? v1 : W0.INSTANCE.getColorScheme(((s)o0), W0.$stable).getSecondary-0d7_KjU();
        KDToggleButtonColors kDToggleButtonColors0 = new KDToggleButtonColors(v8, v9, ((v7 & 8) == 0 ? v2 : b0.copy-wmQWz5c$default(v8, f1, 0.0f, 0.0f, 0.0f, 14, null)), ((v7 & 16) == 0 ? v3 : b0.copy-wmQWz5c$default(v9, f1, 0.0f, 0.0f, 0.0f, 14, null)), ((v7 & 0x20) == 0 ? v4 : v8), ((v7 & 0x40) == 0 ? v5 : W0.INSTANCE.getColorScheme(((s)o0), W0.$stable).getPrimary-0d7_KjU()), null);
        ((s)o0).endReplaceGroup();
        return kDToggleButtonColors0;
    }
}

