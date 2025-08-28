package androidx.compose.ui.graphics.vector;

import B.e;

public final class o extends B {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public o(float f, float f1, float f2, float f3) {
        super(false, true, 1, null);
        this.c = f;
        this.d = f1;
        this.e = f2;
        this.f = f3;
    }

    public final float component1() {
        return this.c;
    }

    public final float component2() {
        return this.d;
    }

    public final float component3() {
        return this.e;
    }

    public final float component4() {
        return this.f;
    }

    public final o copy(float f, float f1, float f2, float f3) {
        return new o(f, f1, f2, f3);
    }

    public static o copy$default(o o0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = o0.c;
        }
        if((v & 2) != 0) {
            f1 = o0.d;
        }
        if((v & 4) != 0) {
            f2 = o0.e;
        }
        if((v & 8) != 0) {
            f3 = o0.f;
        }
        return o0.copy(f, f1, f2, f3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(Float.compare(this.c, ((o)object0).c) != 0) {
            return false;
        }
        if(Float.compare(this.d, ((o)object0).d) != 0) {
            return false;
        }
        return Float.compare(this.e, ((o)object0).e) == 0 ? Float.compare(this.f, ((o)object0).f) == 0 : false;
    }

    public final float getX1() {
        return this.c;
    }

    public final float getX2() {
        return this.e;
    }

    public final float getY1() {
        return this.d;
    }

    public final float getY2() {
        return this.f;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.f) + e.a(this.e, e.a(this.d, Float.hashCode(this.c) * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("QuadTo(x1=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", y1=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", x2=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", y2=");
        return e.q(stringBuilder0, this.f, ')');
    }
}

