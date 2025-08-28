package androidx.compose.material3;

import G.a;
import androidx.compose.foundation.r;
import androidx.compose.foundation.s;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import kotlin.f;

public final class d {
    public static final int $stable;
    public static final d INSTANCE;
    public static final float a;
    public static final float b;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        d.a = a.INSTANCE.getContainerHeight-D9Ej5fM();
        d.b = a.INSTANCE.getIconSize-D9Ej5fM();
    }

    @f
    public final C assistChipBorder-d_3_b6Q(long v, long v1, float f, o o0, int v2, int v3) {
        long v4 = (v3 & 1) == 0 ? v : I.getValue(a.INSTANCE.getFlatOutlineColor(), o0, 6);
        long v5 = (v3 & 2) == 0 ? v1 : b0.copy-wmQWz5c$default(I.getValue(a.INSTANCE.getFlatDisabledOutlineColor(), o0, 6), a.INSTANCE.getFlatDisabledOutlineOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        return (v3 & 4) == 0 ? new C(v4, v5, f, null) : new C(v4, v5, a.INSTANCE.getFlatOutlineWidth-D9Ej5fM(), null);
    }

    public final r assistChipBorder-h1eT-Ww(boolean z, long v, long v1, float f, o o0, int v2, int v3) {
        long v4 = (v3 & 2) == 0 ? v : I.getValue(a.INSTANCE.getFlatOutlineColor(), o0, 6);
        long v5 = (v3 & 4) == 0 ? v1 : b0.copy-wmQWz5c$default(I.getValue(a.INSTANCE.getFlatDisabledOutlineColor(), o0, 6), a.INSTANCE.getFlatDisabledOutlineOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        float f1 = (v3 & 8) == 0 ? f : a.INSTANCE.getFlatOutlineWidth-D9Ej5fM();
        if(!z) {
            v4 = v5;
        }
        return s.BorderStroke-cXLIe8U(f1, v4);
    }

    public final D assistChipColors(o o0, int v) {
        return this.getDefaultAssistChipColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final D assistChipColors-oq7We08(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, o o0, int v8, int v9) {
        long v10 = (v9 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v11 = (v9 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v12 = (v9 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v13 = (v9 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        long v14 = (v9 & 16) == 0 ? v4 : b0.Companion.getUnspecified-0d7_KjU();
        long v15 = (v9 & 0x20) == 0 ? v5 : b0.Companion.getUnspecified-0d7_KjU();
        long v16 = (v9 & 0x40) == 0 ? v6 : b0.Companion.getUnspecified-0d7_KjU();
        if((v9 & 0x80) != 0) {
            long v17 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultAssistChipColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-FD3wquc(v10, v11, v12, v13, v14, v15, v16, v17);
        }
        return this.getDefaultAssistChipColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-FD3wquc(v10, v11, v12, v13, v14, v15, v16, v7);
    }

    public final F assistChipElevation-aqJV_2Y(float f, float f1, float f2, float f3, float f4, float f5, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = a.INSTANCE.getFlatContainerElevation-D9Ej5fM();
        }
        float f6 = (v1 & 2) == 0 ? f1 : f;
        float f7 = (v1 & 4) == 0 ? f2 : f;
        float f8 = (v1 & 8) == 0 ? f3 : f;
        if((v1 & 16) != 0) {
            f4 = a.INSTANCE.getDraggedContainerElevation-D9Ej5fM();
        }
        return (v1 & 0x20) == 0 ? new F(f, f6, f7, f8, f4, f5, null) : new F(f, f6, f7, f8, f4, f, null);
    }

    public final D elevatedAssistChipColors(o o0, int v) {
        return this.getDefaultElevatedAssistChipColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final D elevatedAssistChipColors-oq7We08(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, o o0, int v8, int v9) {
        long v10 = (v9 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v11 = (v9 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v12 = (v9 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v13 = (v9 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        long v14 = (v9 & 16) == 0 ? v4 : b0.Companion.getUnspecified-0d7_KjU();
        long v15 = (v9 & 0x20) == 0 ? v5 : b0.Companion.getUnspecified-0d7_KjU();
        long v16 = (v9 & 0x40) == 0 ? v6 : b0.Companion.getUnspecified-0d7_KjU();
        long v17 = (v9 & 0x80) == 0 ? v7 : b0.Companion.getUnspecified-0d7_KjU();
        G g0 = W0.INSTANCE.getColorScheme(o0, 6);
        return w2.INSTANCE.getDefaultElevatedSuggestionChipColors$material3_release(g0).copy-FD3wquc(v10, v11, v12, v13, v14, v15, v16, v17);
    }

    public final F elevatedAssistChipElevation-aqJV_2Y(float f, float f1, float f2, float f3, float f4, float f5, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = a.INSTANCE.getElevatedContainerElevation-D9Ej5fM();
        }
        if((v1 & 2) != 0) {
            f1 = a.INSTANCE.getElevatedPressedContainerElevation-D9Ej5fM();
        }
        if((v1 & 4) != 0) {
            f2 = a.INSTANCE.getElevatedFocusContainerElevation-D9Ej5fM();
        }
        if((v1 & 8) != 0) {
            f3 = a.INSTANCE.getElevatedHoverContainerElevation-D9Ej5fM();
        }
        if((v1 & 16) != 0) {
            f4 = a.INSTANCE.getDraggedContainerElevation-D9Ej5fM();
        }
        if((v1 & 0x20) != 0) {
            f5 = a.INSTANCE.getElevatedDisabledContainerElevation-D9Ej5fM();
        }
        return new F(f, f1, f2, f3, f4, f5, null);
    }

    public final D getDefaultAssistChipColors$material3_release(G g0) {
        D d0 = g0.getDefaultAssistChipColorsCached$material3_release();
        if(d0 == null) {
            d0 = new D(b0.Companion.getTransparent-0d7_KjU(), I.fromToken(g0, a.INSTANCE.getLabelTextColor()), I.fromToken(g0, a.INSTANCE.getIconColor()), I.fromToken(g0, a.INSTANCE.getIconColor()), b0.Companion.getTransparent-0d7_KjU(), b0.copy-wmQWz5c$default(I.fromToken(g0, a.INSTANCE.getDisabledLabelTextColor()), a.INSTANCE.getDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, a.INSTANCE.getDisabledIconColor()), a.INSTANCE.getDisabledIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, a.INSTANCE.getDisabledIconColor()), a.INSTANCE.getDisabledIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultAssistChipColorsCached$material3_release(d0);
        }
        return d0;
    }

    public final D getDefaultElevatedAssistChipColors$material3_release(G g0) {
        D d0 = g0.getDefaultElevatedAssistChipColorsCached$material3_release();
        if(d0 == null) {
            d0 = new D(I.fromToken(g0, a.INSTANCE.getElevatedContainerColor()), I.fromToken(g0, a.INSTANCE.getLabelTextColor()), I.fromToken(g0, a.INSTANCE.getIconColor()), I.fromToken(g0, a.INSTANCE.getIconColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, a.INSTANCE.getElevatedDisabledContainerColor()), a.INSTANCE.getElevatedDisabledContainerOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, a.INSTANCE.getDisabledLabelTextColor()), a.INSTANCE.getDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, a.INSTANCE.getDisabledIconColor()), a.INSTANCE.getDisabledIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, a.INSTANCE.getDisabledIconColor()), a.INSTANCE.getDisabledIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultElevatedAssistChipColorsCached$material3_release(d0);
        }
        return d0;
    }

    public final float getHeight-D9Ej5fM() {
        return d.a;
    }

    public final float getIconSize-D9Ej5fM() {
        return d.b;
    }

    public final w1 getShape(o o0, int v) {
        return f2.getValue(a.INSTANCE.getContainerShape(), o0, 6);
    }
}

