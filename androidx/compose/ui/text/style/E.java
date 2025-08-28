package androidx.compose.ui.text.style;

import U7.a;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class e implements TextForegroundStyle {
    public final long a;

    public e(long v, s s0) {
        super();
        this.a = v;
        if(v == 16L) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }

    public final long component1-0d7_KjU() {
        return this.a;
    }

    public final e copy-8_81llA(long v) {
        return new e(v, null);
    }

    public static e copy-8_81llA$default(e e0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = e0.a;
        }
        return e0.copy-8_81llA(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? b0.equals-impl0(this.a, ((e)object0).a) : false;
    }

    @Override  // androidx.compose.ui.text.style.TextForegroundStyle
    public float getAlpha() {
        return b0.getAlpha-impl(this.getColor-0d7_KjU());
    }

    @Override  // androidx.compose.ui.text.style.TextForegroundStyle
    public P getBrush() {
        return null;
    }

    @Override  // androidx.compose.ui.text.style.TextForegroundStyle
    public long getColor-0d7_KjU() {
        return this.a;
    }

    public final long getValue-0d7_KjU() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.a);
    }

    @Override  // androidx.compose.ui.text.style.TextForegroundStyle
    public TextForegroundStyle merge(TextForegroundStyle textForegroundStyle0) {
        return TextForegroundStyle.super.merge(textForegroundStyle0);
    }

    @Override  // androidx.compose.ui.text.style.TextForegroundStyle
    public TextForegroundStyle takeOrElse(a a0) {
        return TextForegroundStyle.super.takeOrElse(a0);
    }

    @Override
    public String toString() {
        return "ColorStyle(value=" + b0.toString-impl(this.a) + ')';
    }
}

