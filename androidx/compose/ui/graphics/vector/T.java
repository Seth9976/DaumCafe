package androidx.compose.ui.graphics.vector;

import B.e;

public final class t extends B {
    public final float c;

    public t(float f) {
        super(false, false, 3, null);
        this.c = f;
    }

    public final float component1() {
        return this.c;
    }

    public final t copy(float f) {
        return new t(f);
    }

    public static t copy$default(t t0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = t0.c;
        }
        return t0.copy(f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof t ? Float.compare(this.c, ((t)object0).c) == 0 : false;
    }

    public final float getDx() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.c);
    }

    @Override
    public String toString() {
        return e.q(new StringBuilder("RelativeHorizontalTo(dx="), this.c, ')');
    }
}

