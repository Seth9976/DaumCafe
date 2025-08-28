package androidx.compose.ui.graphics.vector;

import B.e;

public final class n extends B {
    public final float c;
    public final float d;

    public n(float f, float f1) {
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

    public final n copy(float f, float f1) {
        return new n(f, f1);
    }

    public static n copy$default(n n0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = n0.c;
        }
        if((v & 2) != 0) {
            f1 = n0.d;
        }
        return n0.copy(f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n)) {
            return false;
        }
        return Float.compare(this.c, ((n)object0).c) == 0 ? Float.compare(this.d, ((n)object0).d) == 0 : false;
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
        StringBuilder stringBuilder0 = new StringBuilder("MoveTo(x=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", y=");
        return e.q(stringBuilder0, this.d, ')');
    }
}

