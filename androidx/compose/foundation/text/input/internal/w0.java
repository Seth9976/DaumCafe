package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.M1;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.e;

public final class w0 {
    public static final v0 Companion;
    public final e a;
    public final LayoutDirection b;
    public final s c;
    public final long d;
    public final float e;
    public final float f;
    public static final u0 g;

    static {
        w0.Companion = new v0(null);
        w0.g = new u0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public w0(e e0, LayoutDirection layoutDirection0, s s0, long v, kotlin.jvm.internal.s s1) {
        super();
        this.a = e0;
        this.b = layoutDirection0;
        this.c = s0;
        this.d = v;
        this.e = e0.getDensity();
        this.f = e0.getFontScale();
    }

    public static final M1 access$getMutationPolicy$cp() {
        return w0.g;
    }

    public final long getConstraints-msEJaDk() {
        return this.d;
    }

    public final e getDensity() {
        return this.a;
    }

    public final float getDensityValue() {
        return this.e;
    }

    public final s getFontFamilyResolver() {
        return this.c;
    }

    public final float getFontScale() {
        return this.f;
    }

    public final LayoutDirection getLayoutDirection() {
        return this.b;
    }

    @Override
    public String toString() {
        return "MeasureInputs(density=" + this.a + ", densityValue=" + this.e + ", fontScale=" + this.f + ", layoutDirection=" + this.b + ", fontFamilyResolver=" + this.c + ", constraints=" + c.toString-impl(this.d) + ')';
    }
}

