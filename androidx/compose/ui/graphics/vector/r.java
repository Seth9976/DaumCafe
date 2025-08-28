package androidx.compose.ui.graphics.vector;

import B.e;
import androidx.compose.animation.j0;

public final class r extends B {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public r(float f, float f1, float f2, boolean z, boolean z1, float f3, float f4) {
        super(false, false, 3, null);
        this.c = f;
        this.d = f1;
        this.e = f2;
        this.f = z;
        this.g = z1;
        this.h = f3;
        this.i = f4;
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

    public final boolean component4() {
        return this.f;
    }

    public final boolean component5() {
        return this.g;
    }

    public final float component6() {
        return this.h;
    }

    public final float component7() {
        return this.i;
    }

    public final r copy(float f, float f1, float f2, boolean z, boolean z1, float f3, float f4) {
        return new r(f, f1, f2, z, z1, f3, f4);
    }

    public static r copy$default(r r0, float f, float f1, float f2, boolean z, boolean z1, float f3, float f4, int v, Object object0) {
        if((v & 1) != 0) {
            f = r0.c;
        }
        if((v & 2) != 0) {
            f1 = r0.d;
        }
        if((v & 4) != 0) {
            f2 = r0.e;
        }
        if((v & 8) != 0) {
            z = r0.f;
        }
        if((v & 16) != 0) {
            z1 = r0.g;
        }
        if((v & 0x20) != 0) {
            f3 = r0.h;
        }
        if((v & 0x40) != 0) {
            f4 = r0.i;
        }
        return r0.copy(f, f1, f2, z, z1, f3, f4);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof r)) {
            return false;
        }
        if(Float.compare(this.c, ((r)object0).c) != 0) {
            return false;
        }
        if(Float.compare(this.d, ((r)object0).d) != 0) {
            return false;
        }
        if(Float.compare(this.e, ((r)object0).e) != 0) {
            return false;
        }
        if(this.f != ((r)object0).f) {
            return false;
        }
        if(this.g != ((r)object0).g) {
            return false;
        }
        return Float.compare(this.h, ((r)object0).h) == 0 ? Float.compare(this.i, ((r)object0).i) == 0 : false;
    }

    public final float getArcStartDx() {
        return this.h;
    }

    public final float getArcStartDy() {
        return this.i;
    }

    public final float getHorizontalEllipseRadius() {
        return this.c;
    }

    public final float getTheta() {
        return this.e;
    }

    public final float getVerticalEllipseRadius() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.i) + e.a(this.h, j0.f(j0.f(e.a(this.e, e.a(this.d, Float.hashCode(this.c) * 0x1F, 0x1F), 0x1F), 0x1F, this.f), 0x1F, this.g), 0x1F);
    }

    public final boolean isMoreThanHalf() {
        return this.f;
    }

    public final boolean isPositiveArc() {
        return this.g;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", verticalEllipseRadius=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", theta=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", isMoreThanHalf=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", isPositiveArc=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", arcStartDx=");
        stringBuilder0.append(this.h);
        stringBuilder0.append(", arcStartDy=");
        return e.q(stringBuilder0, this.i, ')');
    }
}

