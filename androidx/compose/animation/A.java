package androidx.compose.animation;

import B.e;

public final class a {
    public static final int $stable;
    public final float a;
    public final float b;

    public a(float f, float f1) {
        super();
        this.a = f;
        this.b = f1;
    }

    public final float component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    public final a copy(float f, float f1) {
        return new a(f, f1);
    }

    public static a copy$default(a a0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = a0.a;
        }
        if((v & 2) != 0) {
            f1 = a0.b;
        }
        return a0.copy(f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        return Float.compare(this.a, ((a)object0).a) == 0 ? Float.compare(this.b, ((a)object0).b) == 0 : false;
    }

    public final float getDistanceCoefficient() {
        return this.a;
    }

    public final float getVelocityCoefficient() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.b) + Float.hashCode(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("FlingResult(distanceCoefficient=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", velocityCoefficient=");
        return e.q(stringBuilder0, this.b, ')');
    }
}

