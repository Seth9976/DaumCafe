package androidx.glance.layout;

import androidx.compose.animation.j0;
import g0.j;
import kotlin.jvm.internal.s;

public final class r {
    public static final int $stable;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public r(float f, float f1, float f2, float f3, float f4, float f5, int v, s s0) {
        this(((v & 1) == 0 ? f : 0.0f), ((v & 2) == 0 ? f1 : 0.0f), ((v & 4) == 0 ? f2 : 0.0f), ((v & 8) == 0 ? f3 : 0.0f), ((v & 16) == 0 ? f4 : 0.0f), ((v & 0x20) == 0 ? f5 : 0.0f), null);
    }

    public r(float f, float f1, float f2, float f3, float f4, float f5, s s0) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
    }

    public final float component1-D9Ej5fM() {
        return this.a;
    }

    public final float component2-D9Ej5fM() {
        return this.b;
    }

    public final float component3-D9Ej5fM() {
        return this.c;
    }

    public final float component4-D9Ej5fM() {
        return this.d;
    }

    public final float component5-D9Ej5fM() {
        return this.e;
    }

    public final float component6-D9Ej5fM() {
        return this.f;
    }

    public final r copy-erZIsFM(float f, float f1, float f2, float f3, float f4, float f5) {
        return new r(f, f1, f2, f3, f4, f5, null);
    }

    public static r copy-erZIsFM$default(r r0, float f, float f1, float f2, float f3, float f4, float f5, int v, Object object0) {
        if((v & 1) != 0) {
            f = r0.a;
        }
        if((v & 2) != 0) {
            f1 = r0.b;
        }
        if((v & 4) != 0) {
            f2 = r0.c;
        }
        if((v & 8) != 0) {
            f3 = r0.d;
        }
        if((v & 16) != 0) {
            f4 = r0.e;
        }
        if((v & 0x20) != 0) {
            f5 = r0.f;
        }
        return r0.copy-erZIsFM(f, f1, f2, f3, f4, f5);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof r)) {
            return false;
        }
        if(!j.equals-impl0(this.a, ((r)object0).a)) {
            return false;
        }
        if(!j.equals-impl0(this.b, ((r)object0).b)) {
            return false;
        }
        if(!j.equals-impl0(this.c, ((r)object0).c)) {
            return false;
        }
        if(!j.equals-impl0(this.d, ((r)object0).d)) {
            return false;
        }
        return j.equals-impl0(this.e, ((r)object0).e) ? j.equals-impl0(this.f, ((r)object0).f) : false;
    }

    public final float getBottom-D9Ej5fM() {
        return this.f;
    }

    public final float getEnd-D9Ej5fM() {
        return this.e;
    }

    public final float getLeft-D9Ej5fM() {
        return this.a;
    }

    public final float getRight-D9Ej5fM() {
        return this.d;
    }

    public final float getStart-D9Ej5fM() {
        return this.b;
    }

    public final float getTop-D9Ej5fM() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return j.hashCode-impl(this.f) + j0.b(this.e, j0.b(this.d, j0.b(this.c, j0.b(this.b, j.hashCode-impl(this.a) * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F);
    }

    public final r toAbsolute(boolean z) {
        float f = this.b;
        float f1 = this.e;
        float f2 = this.a + (z ? f1 : f);
        if(!z) {
            f = f1;
        }
        return new r(f2, 0.0f, this.c, this.d + f, 0.0f, this.f, 18, null);
    }

    public final r toRelative(boolean z) {
        float f = this.a;
        float f1 = this.d;
        float f2 = this.b + (z ? f1 : f);
        if(!z) {
            f = f1;
        }
        return new r(0.0f, f2, this.c, 0.0f, this.e + f, this.f, 9, null);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PaddingInDp(left=");
        j0.w(this.a, ", start=", stringBuilder0);
        j0.w(this.b, ", top=", stringBuilder0);
        j0.w(this.c, ", right=", stringBuilder0);
        j0.w(this.d, ", end=", stringBuilder0);
        j0.w(this.e, ", bottom=", stringBuilder0);
        stringBuilder0.append(j.toString-impl(this.f));
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

