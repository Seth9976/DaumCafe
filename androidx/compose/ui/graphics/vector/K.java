package androidx.compose.ui.graphics.vector;

import B.e;

public final class k extends B {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public k(float f, float f1, float f2, float f3, float f4, float f5) {
        super(true, false, 2, null);
        this.c = f;
        this.d = f1;
        this.e = f2;
        this.f = f3;
        this.g = f4;
        this.h = f5;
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

    public final float component5() {
        return this.g;
    }

    public final float component6() {
        return this.h;
    }

    public final k copy(float f, float f1, float f2, float f3, float f4, float f5) {
        return new k(f, f1, f2, f3, f4, f5);
    }

    public static k copy$default(k k0, float f, float f1, float f2, float f3, float f4, float f5, int v, Object object0) {
        if((v & 1) != 0) {
            f = k0.c;
        }
        if((v & 2) != 0) {
            f1 = k0.d;
        }
        if((v & 4) != 0) {
            f2 = k0.e;
        }
        if((v & 8) != 0) {
            f3 = k0.f;
        }
        if((v & 16) != 0) {
            f4 = k0.g;
        }
        if((v & 0x20) != 0) {
            f5 = k0.h;
        }
        return k0.copy(f, f1, f2, f3, f4, f5);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof k)) {
            return false;
        }
        if(Float.compare(this.c, ((k)object0).c) != 0) {
            return false;
        }
        if(Float.compare(this.d, ((k)object0).d) != 0) {
            return false;
        }
        if(Float.compare(this.e, ((k)object0).e) != 0) {
            return false;
        }
        if(Float.compare(this.f, ((k)object0).f) != 0) {
            return false;
        }
        return Float.compare(this.g, ((k)object0).g) == 0 ? Float.compare(this.h, ((k)object0).h) == 0 : false;
    }

    public final float getX1() {
        return this.c;
    }

    public final float getX2() {
        return this.e;
    }

    public final float getX3() {
        return this.g;
    }

    public final float getY1() {
        return this.d;
    }

    public final float getY2() {
        return this.f;
    }

    public final float getY3() {
        return this.h;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.h) + e.a(this.g, e.a(this.f, e.a(this.e, e.a(this.d, Float.hashCode(this.c) * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CurveTo(x1=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", y1=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", x2=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", y2=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", x3=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", y3=");
        return e.q(stringBuilder0, this.h, ')');
    }
}

