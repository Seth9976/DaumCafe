package androidx.compose.ui.graphics.vector;

import B.e;

public final class s extends B {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public s(float f, float f1, float f2, float f3, float f4, float f5) {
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

    public final s copy(float f, float f1, float f2, float f3, float f4, float f5) {
        return new s(f, f1, f2, f3, f4, f5);
    }

    public static s copy$default(s s0, float f, float f1, float f2, float f3, float f4, float f5, int v, Object object0) {
        if((v & 1) != 0) {
            f = s0.c;
        }
        if((v & 2) != 0) {
            f1 = s0.d;
        }
        if((v & 4) != 0) {
            f2 = s0.e;
        }
        if((v & 8) != 0) {
            f3 = s0.f;
        }
        if((v & 16) != 0) {
            f4 = s0.g;
        }
        if((v & 0x20) != 0) {
            f5 = s0.h;
        }
        return s0.copy(f, f1, f2, f3, f4, f5);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof s)) {
            return false;
        }
        if(Float.compare(this.c, ((s)object0).c) != 0) {
            return false;
        }
        if(Float.compare(this.d, ((s)object0).d) != 0) {
            return false;
        }
        if(Float.compare(this.e, ((s)object0).e) != 0) {
            return false;
        }
        if(Float.compare(this.f, ((s)object0).f) != 0) {
            return false;
        }
        return Float.compare(this.g, ((s)object0).g) == 0 ? Float.compare(this.h, ((s)object0).h) == 0 : false;
    }

    public final float getDx1() {
        return this.c;
    }

    public final float getDx2() {
        return this.e;
    }

    public final float getDx3() {
        return this.g;
    }

    public final float getDy1() {
        return this.d;
    }

    public final float getDy2() {
        return this.f;
    }

    public final float getDy3() {
        return this.h;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.h) + e.a(this.g, e.a(this.f, e.a(this.e, e.a(this.d, Float.hashCode(this.c) * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RelativeCurveTo(dx1=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", dy1=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", dx2=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", dy2=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", dx3=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", dy3=");
        return e.q(stringBuilder0, this.h, ')');
    }
}

