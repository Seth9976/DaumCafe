package androidx.compose.ui.graphics.vector;

import B.e;

public final class x extends B {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public x(float f, float f1, float f2, float f3) {
        super(true, false, 2, null);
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

    public final x copy(float f, float f1, float f2, float f3) {
        return new x(f, f1, f2, f3);
    }

    public static x copy$default(x x0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = x0.c;
        }
        if((v & 2) != 0) {
            f1 = x0.d;
        }
        if((v & 4) != 0) {
            f2 = x0.e;
        }
        if((v & 8) != 0) {
            f3 = x0.f;
        }
        return x0.copy(f, f1, f2, f3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof x)) {
            return false;
        }
        if(Float.compare(this.c, ((x)object0).c) != 0) {
            return false;
        }
        if(Float.compare(this.d, ((x)object0).d) != 0) {
            return false;
        }
        return Float.compare(this.e, ((x)object0).e) == 0 ? Float.compare(this.f, ((x)object0).f) == 0 : false;
    }

    public final float getDx1() {
        return this.c;
    }

    public final float getDx2() {
        return this.e;
    }

    public final float getDy1() {
        return this.d;
    }

    public final float getDy2() {
        return this.f;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.f) + e.a(this.e, e.a(this.d, Float.hashCode(this.c) * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", dy1=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", dx2=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", dy2=");
        return e.q(stringBuilder0, this.f, ')');
    }
}

