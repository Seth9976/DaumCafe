package androidx.compose.ui;

import B.e;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.B;
import g0.v;

public final class i implements g {
    public static final int $stable;
    public final float a;
    public final float b;

    public i(float f, float f1) {
        super();
        this.a = f;
        this.b = f1;
    }

    @Override  // androidx.compose.ui.g
    public long align-KFBX0sM(long v, long v1, LayoutDirection layoutDirection0) {
        long v2 = B.IntSize(A.getWidth-impl(v1) - A.getWidth-impl(v), A.getHeight-impl(v1) - A.getHeight-impl(v));
        return v.IntOffset(Math.round((this.a + 1.0f) * (((float)A.getWidth-impl(v2)) / 2.0f)), Math.round((this.b + 1.0f) * (((float)A.getHeight-impl(v2)) / 2.0f)));
    }

    public final float component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    public final i copy(float f, float f1) {
        return new i(f, f1);
    }

    public static i copy$default(i i0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = i0.a;
        }
        if((v & 2) != 0) {
            f1 = i0.b;
        }
        return i0.copy(f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        return Float.compare(this.a, ((i)object0).a) == 0 ? Float.compare(this.b, ((i)object0).b) == 0 : false;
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
        StringBuilder stringBuilder0 = new StringBuilder("BiasAbsoluteAlignment(horizontalBias=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", verticalBias=");
        return e.q(stringBuilder0, this.b, ')');
    }
}

