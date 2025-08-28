package androidx.compose.material3;

import G.e0;
import G.j;
import G.s;
import G.w;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.r;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import kotlin.f;

public final class o {
    public static final int $stable;
    public static final o INSTANCE;
    public static final O0 a;
    public static final O0 b;
    public static final O0 c;
    public static final O0 d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;

    static {
        o.INSTANCE = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        O0 o00 = PaddingKt.PaddingValues-a9UjIt4(24.0f, 8.0f, 24.0f, 8.0f);
        o.a = o00;
        o.b = PaddingKt.PaddingValues-a9UjIt4(16.0f, 8.0f, 24.0f, 8.0f);
        o.c = PaddingKt.PaddingValues-a9UjIt4(12.0f, o00.calculateTopPadding-D9Ej5fM(), 12.0f, o00.calculateBottomPadding-D9Ej5fM());
        o.d = PaddingKt.PaddingValues-a9UjIt4(12.0f, o00.calculateTopPadding-D9Ej5fM(), 16.0f, o00.calculateBottomPadding-D9Ej5fM());
        o.e = 58.0f;
        o.f = 40.0f;
        o.g = s.INSTANCE.getIconSize-D9Ej5fM();
        o.h = 8.0f;
    }

    public final n buttonColors(androidx.compose.runtime.o o0, int v) {
        return this.getDefaultButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final n buttonColors-ro_MJ88(long v, long v1, long v2, long v3, androidx.compose.runtime.o o0, int v4, int v5) {
        long v6 = (v5 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v7 = (v5 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v8 = (v5 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        if((v5 & 8) != 0) {
            long v9 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v9);
        }
        return this.getDefaultButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v3);
    }

    public final q buttonElevation-R_JCAzs(float f, float f1, float f2, float f3, float f4, androidx.compose.runtime.o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = s.INSTANCE.getContainerElevation-D9Ej5fM();
        }
        if((v1 & 2) != 0) {
            f1 = s.INSTANCE.getPressedContainerElevation-D9Ej5fM();
        }
        if((v1 & 4) != 0) {
            f2 = s.INSTANCE.getFocusContainerElevation-D9Ej5fM();
        }
        if((v1 & 8) != 0) {
            f3 = s.INSTANCE.getHoverContainerElevation-D9Ej5fM();
        }
        if((v1 & 16) != 0) {
            f4 = s.INSTANCE.getDisabledContainerElevation-D9Ej5fM();
        }
        return new q(f, f1, f2, f3, f4, null);
    }

    public final n elevatedButtonColors(androidx.compose.runtime.o o0, int v) {
        return this.getDefaultElevatedButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final n elevatedButtonColors-ro_MJ88(long v, long v1, long v2, long v3, androidx.compose.runtime.o o0, int v4, int v5) {
        long v6 = (v5 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v7 = (v5 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v8 = (v5 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        if((v5 & 8) != 0) {
            long v9 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultElevatedButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v9);
        }
        return this.getDefaultElevatedButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v3);
    }

    public final q elevatedButtonElevation-R_JCAzs(float f, float f1, float f2, float f3, float f4, androidx.compose.runtime.o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = j.INSTANCE.getContainerElevation-D9Ej5fM();
        }
        if((v1 & 2) != 0) {
            f1 = j.INSTANCE.getPressedContainerElevation-D9Ej5fM();
        }
        if((v1 & 4) != 0) {
            f2 = j.INSTANCE.getFocusContainerElevation-D9Ej5fM();
        }
        if((v1 & 8) != 0) {
            f3 = j.INSTANCE.getHoverContainerElevation-D9Ej5fM();
        }
        if((v1 & 16) != 0) {
            f4 = j.INSTANCE.getDisabledContainerElevation-D9Ej5fM();
        }
        return new q(f, f1, f2, f3, f4, null);
    }

    public final n filledTonalButtonColors(androidx.compose.runtime.o o0, int v) {
        return this.getDefaultFilledTonalButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final n filledTonalButtonColors-ro_MJ88(long v, long v1, long v2, long v3, androidx.compose.runtime.o o0, int v4, int v5) {
        long v6 = (v5 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v7 = (v5 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v8 = (v5 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        if((v5 & 8) != 0) {
            long v9 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultFilledTonalButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v9);
        }
        return this.getDefaultFilledTonalButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v3);
    }

    public final q filledTonalButtonElevation-R_JCAzs(float f, float f1, float f2, float f3, float f4, androidx.compose.runtime.o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = w.INSTANCE.getContainerElevation-D9Ej5fM();
        }
        if((v1 & 2) != 0) {
            f1 = w.INSTANCE.getPressedContainerElevation-D9Ej5fM();
        }
        if((v1 & 4) != 0) {
            f2 = w.INSTANCE.getFocusContainerElevation-D9Ej5fM();
        }
        if((v1 & 8) != 0) {
            f3 = w.INSTANCE.getHoverContainerElevation-D9Ej5fM();
        }
        if((v1 & 16) != 0) {
            f4 = 0.0f;
        }
        return new q(f, f1, f2, f3, f4, null);
    }

    public final O0 getButtonWithIconContentPadding() {
        return o.b;
    }

    public final O0 getContentPadding() {
        return o.a;
    }

    public final n getDefaultButtonColors$material3_release(G g0) {
        n n0 = g0.getDefaultButtonColorsCached$material3_release();
        if(n0 == null) {
            n0 = new n(I.fromToken(g0, s.INSTANCE.getContainerColor()), I.fromToken(g0, s.INSTANCE.getLabelTextColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, s.INSTANCE.getDisabledContainerColor()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, s.INSTANCE.getDisabledLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultButtonColorsCached$material3_release(n0);
        }
        return n0;
    }

    public final n getDefaultElevatedButtonColors$material3_release(G g0) {
        n n0 = g0.getDefaultElevatedButtonColorsCached$material3_release();
        if(n0 == null) {
            n0 = new n(I.fromToken(g0, j.INSTANCE.getContainerColor()), I.fromToken(g0, j.INSTANCE.getLabelTextColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, j.INSTANCE.getDisabledContainerColor()), j.INSTANCE.getDisabledContainerOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, j.INSTANCE.getDisabledLabelTextColor()), j.INSTANCE.getDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultElevatedButtonColorsCached$material3_release(n0);
        }
        return n0;
    }

    public final n getDefaultFilledTonalButtonColors$material3_release(G g0) {
        n n0 = g0.getDefaultFilledTonalButtonColorsCached$material3_release();
        if(n0 == null) {
            n0 = new n(I.fromToken(g0, w.INSTANCE.getContainerColor()), I.fromToken(g0, w.INSTANCE.getLabelTextColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, w.INSTANCE.getDisabledContainerColor()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, w.INSTANCE.getDisabledLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultFilledTonalButtonColorsCached$material3_release(n0);
        }
        return n0;
    }

    public final n getDefaultOutlinedButtonColors$material3_release(G g0) {
        n n0 = g0.getDefaultOutlinedButtonColorsCached$material3_release();
        if(n0 == null) {
            n0 = new n(b0.Companion.getTransparent-0d7_KjU(), I.fromToken(g0, G.I.INSTANCE.getLabelTextColor()), b0.Companion.getTransparent-0d7_KjU(), b0.copy-wmQWz5c$default(I.fromToken(g0, G.I.INSTANCE.getDisabledLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultOutlinedButtonColorsCached$material3_release(n0);
        }
        return n0;
    }

    public final n getDefaultTextButtonColors$material3_release(G g0) {
        n n0 = g0.getDefaultTextButtonColorsCached$material3_release();
        if(n0 == null) {
            n0 = new n(b0.Companion.getTransparent-0d7_KjU(), I.fromToken(g0, e0.INSTANCE.getLabelTextColor()), b0.Companion.getTransparent-0d7_KjU(), b0.copy-wmQWz5c$default(I.fromToken(g0, e0.INSTANCE.getDisabledLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultTextButtonColorsCached$material3_release(n0);
        }
        return n0;
    }

    public final w1 getElevatedShape(androidx.compose.runtime.o o0, int v) {
        return f2.getValue(j.INSTANCE.getContainerShape(), o0, 6);
    }

    public final w1 getFilledTonalShape(androidx.compose.runtime.o o0, int v) {
        return f2.getValue(w.INSTANCE.getContainerShape(), o0, 6);
    }

    public final float getIconSize-D9Ej5fM() {
        return o.g;
    }

    public final float getIconSpacing-D9Ej5fM() {
        return o.h;
    }

    public final float getMinHeight-D9Ej5fM() {
        return o.f;
    }

    public final float getMinWidth-D9Ej5fM() {
        return o.e;
    }

    @f
    public final r getOutlinedButtonBorder(androidx.compose.runtime.o o0, int v) {
        return androidx.compose.foundation.s.BorderStroke-cXLIe8U(G.I.INSTANCE.getOutlineWidth-D9Ej5fM(), I.getValue(G.I.INSTANCE.getOutlineColor(), o0, 6));
    }

    public final w1 getOutlinedShape(androidx.compose.runtime.o o0, int v) {
        return f2.getValue(G.I.INSTANCE.getContainerShape(), o0, 6);
    }

    public final w1 getShape(androidx.compose.runtime.o o0, int v) {
        return f2.getValue(s.INSTANCE.getContainerShape(), o0, 6);
    }

    public final O0 getTextButtonContentPadding() {
        return o.c;
    }

    public final O0 getTextButtonWithIconContentPadding() {
        return o.d;
    }

    public final w1 getTextShape(androidx.compose.runtime.o o0, int v) {
        return f2.getValue(e0.INSTANCE.getContainerShape(), o0, 6);
    }

    public final r outlinedButtonBorder(boolean z, androidx.compose.runtime.o o0, int v, int v1) {
        long v2;
        if((v1 & 1) != 0) {
            z = true;
        }
        G.I i0 = G.I.INSTANCE;
        float f = i0.getOutlineWidth-D9Ej5fM();
        if(z) {
            ((androidx.compose.runtime.s)o0).startReplaceGroup(0xCCFC73AC);
            v2 = I.getValue(i0.getOutlineColor(), ((androidx.compose.runtime.s)o0), 6);
            ((androidx.compose.runtime.s)o0).endReplaceGroup();
            return androidx.compose.foundation.s.BorderStroke-cXLIe8U(f, v2);
        }
        ((androidx.compose.runtime.s)o0).startReplaceGroup(-855783004);
        v2 = b0.copy-wmQWz5c$default(I.getValue(i0.getOutlineColor(), ((androidx.compose.runtime.s)o0), 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return androidx.compose.foundation.s.BorderStroke-cXLIe8U(f, v2);
    }

    public final n outlinedButtonColors(androidx.compose.runtime.o o0, int v) {
        return this.getDefaultOutlinedButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final n outlinedButtonColors-ro_MJ88(long v, long v1, long v2, long v3, androidx.compose.runtime.o o0, int v4, int v5) {
        long v6 = (v5 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v7 = (v5 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v8 = (v5 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        if((v5 & 8) != 0) {
            long v9 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultOutlinedButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v9);
        }
        return this.getDefaultOutlinedButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v3);
    }

    public final n textButtonColors(androidx.compose.runtime.o o0, int v) {
        return this.getDefaultTextButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final n textButtonColors-ro_MJ88(long v, long v1, long v2, long v3, androidx.compose.runtime.o o0, int v4, int v5) {
        long v6 = (v5 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v7 = (v5 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v8 = (v5 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        if((v5 & 8) != 0) {
            long v9 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultTextButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v9);
        }
        return this.getDefaultTextButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v3);
    }
}

