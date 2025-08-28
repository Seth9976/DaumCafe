package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.B;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.m0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;

public final class e {
    public static final int $stable;
    public static final d Companion;
    public final LayoutDirection a;
    public final k0 b;
    public final g0.e c;
    public final s d;
    public final k0 e;
    public float f;
    public float g;
    public static e h;

    static {
        e.Companion = new d(null);
        e.$stable = 8;
    }

    public e(LayoutDirection layoutDirection0, k0 k00, g0.e e0, s s0, kotlin.jvm.internal.s s1) {
        super();
        this.a = layoutDirection0;
        this.b = k00;
        this.c = e0;
        this.d = s0;
        this.e = m0.resolveDefaults(k00, layoutDirection0);
        this.f = NaNf;
        this.g = NaNf;
    }

    public static final e access$getLast$cp() {
        return e.h;
    }

    public static final void access$setLast$cp(e e0) {
        e.h = e0;
    }

    public final long coerceMinLines-Oh53vG4$foundation_release(long v, int v1) {
        float f = this.g;
        float f1 = this.f;
        if(Float.isNaN(f) || Float.isNaN(f1)) {
            long v2 = g0.d.Constraints$default(0, 0, 0, 0, 15, null);
            f = ((AndroidParagraph)B.Paragraph-UdtVg6A$default(f.access$getEmptyTextReplacement$p(), this.e, v2, this.c, this.d, null, null, 1, false, 0x60, null)).getHeight();
            long v3 = g0.d.Constraints$default(0, 0, 0, 0, 15, null);
            f1 = ((AndroidParagraph)B.Paragraph-UdtVg6A$default(f.access$getTwoLineTextReplacement$p(), this.e, v3, this.c, this.d, null, null, 2, false, 0x60, null)).getHeight() - f;
            this.g = f;
            this.f = f1;
        }
        return v1 == 1 ? g0.d.Constraints(c.getMinWidth-impl(v), c.getMaxWidth-impl(v), c.getMinHeight-impl(v), c.getMaxHeight-impl(v)) : g0.d.Constraints(c.getMinWidth-impl(v), c.getMaxWidth-impl(v), Z7.B.coerceAtMost(Z7.B.coerceAtLeast(Math.round(f1 * ((float)(v1 - 1)) + f), 0), c.getMaxHeight-impl(v)), c.getMaxHeight-impl(v));
    }

    public final g0.e getDensity() {
        return this.c;
    }

    public final s getFontFamilyResolver() {
        return this.d;
    }

    public final k0 getInputTextStyle() {
        return this.b;
    }

    public final LayoutDirection getLayoutDirection() {
        return this.a;
    }
}

