package androidx.compose.ui.graphics.vector;

import B.e;

public final class u extends B {
    public final float c;
    public final float d;

    public u(float f, float f1) {
        super(false, false, 3, null);
        this.c = f;
        this.d = f1;
    }

    public final float component1() {
        return this.c;
    }

    public final float component2() {
        return this.d;
    }

    public final u copy(float f, float f1) {
        return new u(f, f1);
    }

    public static u copy$default(u u0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = u0.c;
        }
        if((v & 2) != 0) {
            f1 = u0.d;
        }
        return u0.copy(f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof u)) {
            return false;
        }
        return Float.compare(this.c, ((u)object0).c) == 0 ? Float.compare(this.d, ((u)object0).d) == 0 : false;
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
        StringBuilder stringBuilder0 = new StringBuilder("RelativeLineTo(dx=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", dy=");
        return e.q(stringBuilder0, this.d, ')');
    }
}

