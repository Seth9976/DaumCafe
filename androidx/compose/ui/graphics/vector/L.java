package androidx.compose.ui.graphics.vector;

import B.e;

public final class l extends B {
    public final float c;

    public l(float f) {
        super(false, false, 3, null);
        this.c = f;
    }

    public final float component1() {
        return this.c;
    }

    public final l copy(float f) {
        return new l(f);
    }

    public static l copy$default(l l0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = l0.c;
        }
        return l0.copy(f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof l ? Float.compare(this.c, ((l)object0).c) == 0 : false;
    }

    public final float getX() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.c);
    }

    @Override
    public String toString() {
        return e.q(new StringBuilder("HorizontalTo(x="), this.c, ')');
    }
}

