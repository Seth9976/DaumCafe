package androidx.compose.foundation.layout;

import B.e;

public final class r0 {
    public static final int $stable = 8;
    public float a;

    public r0(float f) {
        super();
        this.a = f;
    }

    public final float component1() {
        return this.a;
    }

    public final r0 copy(float f) {
        return new r0(f);
    }

    public static r0 copy$default(r0 r00, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = r00.a;
        }
        return r00.copy(f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof r0 ? Float.compare(this.a, ((r0)object0).a) == 0 : false;
    }

    public final float getFillCrossAxisFraction() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.a);
    }

    public final void setFillCrossAxisFraction(float f) {
        this.a = f;
    }

    @Override
    public String toString() {
        return e.q(new StringBuilder("FlowLayoutData(fillCrossAxisFraction="), this.a, ')');
    }
}

