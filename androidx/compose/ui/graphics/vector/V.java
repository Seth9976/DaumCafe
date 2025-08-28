package androidx.compose.ui.graphics.vector;

import B.e;

public final class v extends B {
    public final float c;
    public final float d;

    public v(float f, float f1) {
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

    public final v copy(float f, float f1) {
        return new v(f, f1);
    }

    public static v copy$default(v v0, float f, float f1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            f = v0.c;
        }
        if((v1 & 2) != 0) {
            f1 = v0.d;
        }
        return v0.copy(f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        return Float.compare(this.c, ((v)object0).c) == 0 ? Float.compare(this.d, ((v)object0).d) == 0 : false;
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
        StringBuilder stringBuilder0 = new StringBuilder("RelativeMoveTo(dx=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", dy=");
        return e.q(stringBuilder0, this.d, ')');
    }
}

