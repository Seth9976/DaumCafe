package androidx.compose.ui.graphics.vector;

import B.e;

public final class y extends B {
    public final float c;
    public final float d;

    public y(float f, float f1) {
        super(false, true, 1, null);
        this.c = f;
        this.d = f1;
    }

    public final float component1() {
        return this.c;
    }

    public final float component2() {
        return this.d;
    }

    public final y copy(float f, float f1) {
        return new y(f, f1);
    }

    public static y copy$default(y y0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = y0.c;
        }
        if((v & 2) != 0) {
            f1 = y0.d;
        }
        return y0.copy(f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof y)) {
            return false;
        }
        return Float.compare(this.c, ((y)object0).c) == 0 ? Float.compare(this.d, ((y)object0).d) == 0 : false;
    }

    public final float getDx() {
        return this.c;
    }

    public final float getDy() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.d) + Float.hashCode(this.c) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", dy=");
        return e.q(stringBuilder0, this.d, ')');
    }
}

