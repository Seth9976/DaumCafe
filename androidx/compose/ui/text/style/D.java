package androidx.compose.ui.text.style;

import B.e;
import U7.a;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.r1;
import kotlin.jvm.internal.A;

public final class d implements TextForegroundStyle {
    public final r1 a;
    public final float b;

    public d(r1 r10, float f) {
        super();
        this.a = r10;
        this.b = f;
    }

    public final r1 component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    public final d copy(r1 r10, float f) {
        return new d(r10, f);
    }

    public static d copy$default(d d0, r1 r10, float f, int v, Object object0) {
        if((v & 1) != 0) {
            r10 = d0.a;
        }
        if((v & 2) != 0) {
            f = d0.b;
        }
        return d0.copy(r10, f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        return A.areEqual(this.a, ((d)object0).a) ? Float.compare(this.b, ((d)object0).b) == 0 : false;
    }

    @Override  // androidx.compose.ui.text.style.TextForegroundStyle
    public float getAlpha() {
        return this.b;
    }

    @Override  // androidx.compose.ui.text.style.TextForegroundStyle
    public P getBrush() {
        return this.a;
    }

    @Override  // androidx.compose.ui.text.style.TextForegroundStyle
    public long getColor-0d7_KjU() {
        return b0.Companion.getUnspecified-0d7_KjU();
    }

    public final r1 getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.b) + this.a.hashCode() * 0x1F;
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
        StringBuilder stringBuilder0 = new StringBuilder("BrushStyle(value=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", alpha=");
        return e.q(stringBuilder0, this.b, ')');
    }
}

