package androidx.compose.material3;

import G.a;
import G.c0;
import androidx.compose.foundation.r;
import androidx.compose.foundation.s;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import kotlin.f;

public final class w2 {
    public static final int $stable;
    public static final w2 INSTANCE;
    public static final float a;
    public static final float b;

    static {
        w2.INSTANCE = new w2();  // 初始化器: Ljava/lang/Object;-><init>()V
        w2.a = c0.INSTANCE.getContainerHeight-D9Ej5fM();
        w2.b = c0.INSTANCE.getLeadingIconSize-D9Ej5fM();
    }

    public final D elevatedSuggestionChipColors(o o0, int v) {
        return this.getDefaultElevatedSuggestionChipColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final D elevatedSuggestionChipColors-5tl4gsc(long v, long v1, long v2, long v3, long v4, long v5, o o0, int v6, int v7) {
        long v8 = (v7 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v9 = (v7 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v10 = (v7 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v11 = (v7 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        long v12 = (v7 & 16) == 0 ? v4 : b0.Companion.getUnspecified-0d7_KjU();
        if((v7 & 0x20) != 0) {
            long v13 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultElevatedSuggestionChipColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-FD3wquc(v8, v9, v10, b0.Companion.getUnspecified-0d7_KjU(), v11, v12, v13, b0.Companion.getUnspecified-0d7_KjU());
        }
        return this.getDefaultElevatedSuggestionChipColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-FD3wquc(v8, v9, v10, b0.Companion.getUnspecified-0d7_KjU(), v11, v12, v5, b0.Companion.getUnspecified-0d7_KjU());
    }

    public final F elevatedSuggestionChipElevation-aqJV_2Y(float f, float f1, float f2, float f3, float f4, float f5, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = c0.INSTANCE.getElevatedContainerElevation-D9Ej5fM();
        }
        if((v1 & 2) != 0) {
            f1 = c0.INSTANCE.getElevatedPressedContainerElevation-D9Ej5fM();
        }
        if((v1 & 4) != 0) {
            f2 = c0.INSTANCE.getElevatedFocusContainerElevation-D9Ej5fM();
        }
        if((v1 & 8) != 0) {
            f3 = c0.INSTANCE.getElevatedHoverContainerElevation-D9Ej5fM();
        }
        if((v1 & 16) != 0) {
            f4 = c0.INSTANCE.getDraggedContainerElevation-D9Ej5fM();
        }
        if((v1 & 0x20) != 0) {
            f5 = c0.INSTANCE.getElevatedDisabledContainerElevation-D9Ej5fM();
        }
        return new F(f, f1, f2, f3, f4, f5, null);
    }

    public final D getDefaultElevatedSuggestionChipColors$material3_release(G g0) {
        D d0 = g0.getDefaultElevatedSuggestionChipColorsCached$material3_release();
        if(d0 == null) {
            d0 = new D(I.fromToken(g0, c0.INSTANCE.getElevatedContainerColor()), I.fromToken(g0, c0.INSTANCE.getLabelTextColor()), I.fromToken(g0, c0.INSTANCE.getLeadingIconColor()), b0.Companion.getUnspecified-0d7_KjU(), b0.copy-wmQWz5c$default(I.fromToken(g0, c0.INSTANCE.getElevatedDisabledContainerColor()), a.INSTANCE.getElevatedDisabledContainerOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, c0.INSTANCE.getDisabledLabelTextColor()), c0.INSTANCE.getDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, a.INSTANCE.getDisabledIconColor()), a.INSTANCE.getDisabledIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.Companion.getUnspecified-0d7_KjU(), null);
            g0.setDefaultElevatedSuggestionChipColorsCached$material3_release(d0);
        }
        return d0;
    }

    public final float getHeight-D9Ej5fM() {
        return w2.a;
    }

    public final float getIconSize-D9Ej5fM() {
        return w2.b;
    }

    public final w1 getShape(o o0, int v) {
        return f2.getValue(c0.INSTANCE.getContainerShape(), o0, 6);
    }

    @f
    public final C suggestionChipBorder-d_3_b6Q(long v, long v1, float f, o o0, int v2, int v3) {
        long v4 = (v3 & 1) == 0 ? v : I.getValue(c0.INSTANCE.getFlatOutlineColor(), o0, 6);
        long v5 = (v3 & 2) == 0 ? v1 : b0.copy-wmQWz5c$default(I.getValue(c0.INSTANCE.getFlatDisabledOutlineColor(), o0, 6), c0.INSTANCE.getFlatDisabledOutlineOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        return (v3 & 4) == 0 ? new C(v4, v5, f, null) : new C(v4, v5, c0.INSTANCE.getFlatOutlineWidth-D9Ej5fM(), null);
    }

    public final r suggestionChipBorder-h1eT-Ww(boolean z, long v, long v1, float f, o o0, int v2, int v3) {
        long v4 = (v3 & 2) == 0 ? v : I.getValue(c0.INSTANCE.getFlatOutlineColor(), o0, 6);
        long v5 = (v3 & 4) == 0 ? v1 : b0.copy-wmQWz5c$default(I.getValue(c0.INSTANCE.getFlatDisabledOutlineColor(), o0, 6), c0.INSTANCE.getFlatDisabledOutlineOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        float f1 = (v3 & 8) == 0 ? f : c0.INSTANCE.getFlatOutlineWidth-D9Ej5fM();
        if(!z) {
            v4 = v5;
        }
        return s.BorderStroke-cXLIe8U(f1, v4);
    }

    public final D suggestionChipColors(o o0, int v) {
        return ChipKt.getDefaultSuggestionChipColors(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final D suggestionChipColors-5tl4gsc(long v, long v1, long v2, long v3, long v4, long v5, o o0, int v6, int v7) {
        long v8 = (v7 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v9 = (v7 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v10 = (v7 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v11 = (v7 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        long v12 = (v7 & 16) == 0 ? v4 : b0.Companion.getUnspecified-0d7_KjU();
        if((v7 & 0x20) != 0) {
            long v13 = b0.Companion.getUnspecified-0d7_KjU();
            return ChipKt.getDefaultSuggestionChipColors(W0.INSTANCE.getColorScheme(o0, 6)).copy-FD3wquc(v8, v9, v10, b0.Companion.getUnspecified-0d7_KjU(), v11, v12, v13, b0.Companion.getUnspecified-0d7_KjU());
        }
        return ChipKt.getDefaultSuggestionChipColors(W0.INSTANCE.getColorScheme(o0, 6)).copy-FD3wquc(v8, v9, v10, b0.Companion.getUnspecified-0d7_KjU(), v11, v12, v5, b0.Companion.getUnspecified-0d7_KjU());
    }

    public final F suggestionChipElevation-aqJV_2Y(float f, float f1, float f2, float f3, float f4, float f5, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = c0.INSTANCE.getFlatContainerElevation-D9Ej5fM();
        }
        float f6 = (v1 & 2) == 0 ? f1 : f;
        float f7 = (v1 & 4) == 0 ? f2 : f;
        float f8 = (v1 & 8) == 0 ? f3 : f;
        if((v1 & 16) != 0) {
            f4 = c0.INSTANCE.getDraggedContainerElevation-D9Ej5fM();
        }
        return (v1 & 0x20) == 0 ? new F(f, f6, f7, f8, f4, f5, null) : new F(f, f6, f7, f8, f4, f, null);
    }
}

