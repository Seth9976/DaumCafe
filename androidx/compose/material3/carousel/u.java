package androidx.compose.material3.carousel;

import B.e;

public final class u {
    public final float a;
    public final boolean b;

    public u(float f, boolean z) {
        super();
        this.a = f;
        this.b = z;
    }

    public final float component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final u copy(float f, boolean z) {
        return new u(f, z);
    }

    public static u copy$default(u u0, float f, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            f = u0.a;
        }
        if((v & 2) != 0) {
            z = u0.b;
        }
        return u0.copy(f, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof u)) {
            return false;
        }
        return Float.compare(this.a, ((u)object0).a) == 0 ? this.b == ((u)object0).b : false;
    }

    public final float getSize() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + Float.hashCode(this.a) * 0x1F;
    }

    public final boolean isAnchor() {
        return this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TmpKeyline(size=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", isAnchor=");
        return e.s(stringBuilder0, this.b, ')');
    }
}

