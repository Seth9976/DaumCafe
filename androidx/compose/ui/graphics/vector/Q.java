package androidx.compose.ui.graphics.vector;

import B.e;

public final class q extends B {
    public final float c;
    public final float d;

    public q(float f, float f1) {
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

    public final q copy(float f, float f1) {
        return new q(f, f1);
    }

    public static q copy$default(q q0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = q0.c;
        }
        if((v & 2) != 0) {
            f1 = q0.d;
        }
        return q0.copy(f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof q)) {
            return false;
        }
        return Float.compare(this.c, ((q)object0).c) == 0 ? Float.compare(this.d, ((q)object0).d) == 0 : false;
    }

    public final float getX() {
        return this.c;
    }

    public final float getY() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.d) + Float.hashCode(this.c) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ReflectiveQuadTo(x=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", y=");
        return e.q(stringBuilder0, this.d, ')');
    }
}

