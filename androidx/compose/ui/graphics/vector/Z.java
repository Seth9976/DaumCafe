package androidx.compose.ui.graphics.vector;

import B.e;

public final class z extends B {
    public final float c;

    public z(float f) {
        super(false, false, 3, null);
        this.c = f;
    }

    public final float component1() {
        return this.c;
    }

    public final z copy(float f) {
        return new z(f);
    }

    public static z copy$default(z z0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = z0.c;
        }
        return z0.copy(f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof z ? Float.compare(this.c, ((z)object0).c) == 0 : false;
    }

    public final float getDy() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.c);
    }

    @Override
    public String toString() {
        return e.q(new StringBuilder("RelativeVerticalTo(dy="), this.c, ')');
    }
}

