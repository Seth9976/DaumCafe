package androidx.compose.ui;

import B.e;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.v;

public final class l implements g {
    public static final int $stable;
    public final float a;
    public final float b;

    public l(float f, float f1) {
        super();
        this.a = f;
        this.b = f1;
    }

    @Override  // androidx.compose.ui.g
    public long align-KFBX0sM(long v, long v1, LayoutDirection layoutDirection0) {
        return v.IntOffset(Math.round(((layoutDirection0 == LayoutDirection.Ltr ? this.a : this.a * -1.0f) + 1.0f) * (((float)(A.getWidth-impl(v1) - A.getWidth-impl(v))) / 2.0f)), Math.round((this.b + 1.0f) * (((float)(A.getHeight-impl(v1) - A.getHeight-impl(v))) / 2.0f)));
    }

    public final float component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    public final l copy(float f, float f1) {
        return new l(f, f1);
    }

    public static l copy$default(l l0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = l0.a;
        }
        if((v & 2) != 0) {
            f1 = l0.b;
        }
        return l0.copy(f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        return Float.compare(this.a, ((l)object0).a) == 0 ? Float.compare(this.b, ((l)object0).b) == 0 : false;
    }

    public final float getHorizontalBias() {
        return this.a;
    }

    public final float getVerticalBias() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.b) + Float.hashCode(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("BiasAlignment(horizontalBias=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", verticalBias=");
        return e.q(stringBuilder0, this.b, ')');
    }
}

