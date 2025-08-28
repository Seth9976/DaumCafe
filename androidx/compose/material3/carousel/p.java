package androidx.compose.material3.carousel;

import B.e;
import androidx.compose.animation.j0;

public final class p {
    public static final int $stable;
    public final float a;
    public final float b;
    public final float c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final float g;

    public p(float f, float f1, float f2, boolean z, boolean z1, boolean z2, float f3) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = z;
        this.e = z1;
        this.f = z2;
        this.g = f3;
    }

    public final float component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    public final float component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final boolean component5() {
        return this.e;
    }

    public final boolean component6() {
        return this.f;
    }

    public final float component7() {
        return this.g;
    }

    public final p copy(float f, float f1, float f2, boolean z, boolean z1, boolean z2, float f3) {
        return new p(f, f1, f2, z, z1, z2, f3);
    }

    public static p copy$default(p p0, float f, float f1, float f2, boolean z, boolean z1, boolean z2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = p0.a;
        }
        if((v & 2) != 0) {
            f1 = p0.b;
        }
        if((v & 4) != 0) {
            f2 = p0.c;
        }
        if((v & 8) != 0) {
            z = p0.d;
        }
        if((v & 16) != 0) {
            z1 = p0.e;
        }
        if((v & 0x20) != 0) {
            z2 = p0.f;
        }
        if((v & 0x40) != 0) {
            f3 = p0.g;
        }
        return p0.copy(f, f1, f2, z, z1, z2, f3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof p)) {
            return false;
        }
        if(Float.compare(this.a, ((p)object0).a) != 0) {
            return false;
        }
        if(Float.compare(this.b, ((p)object0).b) != 0) {
            return false;
        }
        if(Float.compare(this.c, ((p)object0).c) != 0) {
            return false;
        }
        if(this.d != ((p)object0).d) {
            return false;
        }
        if(this.e != ((p)object0).e) {
            return false;
        }
        return this.f == ((p)object0).f ? Float.compare(this.g, ((p)object0).g) == 0 : false;
    }

    public final float getCutoff() {
        return this.g;
    }

    public final float getOffset() {
        return this.b;
    }

    public final float getSize() {
        return this.a;
    }

    public final float getUnadjustedOffset() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.g) + j0.f(j0.f(j0.f(e.a(this.c, e.a(this.b, Float.hashCode(this.a) * 0x1F, 0x1F), 0x1F), 0x1F, this.d), 0x1F, this.e), 0x1F, this.f);
    }

    public final boolean isAnchor() {
        return this.e;
    }

    public final boolean isFocal() {
        return this.d;
    }

    public final boolean isPivot() {
        return this.f;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Keyline(size=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", offset=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", unadjustedOffset=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", isFocal=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", isAnchor=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", isPivot=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", cutoff=");
        return e.q(stringBuilder0, this.g, ')');
    }
}

