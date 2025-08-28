package androidx.compose.foundation.layout;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class V0 {
    public static final int $stable = 8;
    public float a;
    public boolean b;
    public c0 c;
    public r0 d;

    public V0() {
        this(0.0f, false, null, null, 15, null);
    }

    public V0(float f, boolean z, c0 c00, r0 r00) {
        super();
        this.a = f;
        this.b = z;
        this.c = c00;
        this.d = r00;
    }

    public V0(float f, boolean z, c0 c00, r0 r00, int v, s s0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            z = true;
        }
        if((v & 4) != 0) {
            c00 = null;
        }
        if((v & 8) != 0) {
            r00 = null;
        }
        this(f, z, c00, r00);
    }

    public final float component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final c0 component3() {
        return this.c;
    }

    public final r0 component4() {
        return this.d;
    }

    public final V0 copy(float f, boolean z, c0 c00, r0 r00) {
        return new V0(f, z, c00, r00);
    }

    public static V0 copy$default(V0 v00, float f, boolean z, c0 c00, r0 r00, int v, Object object0) {
        if((v & 1) != 0) {
            f = v00.a;
        }
        if((v & 2) != 0) {
            z = v00.b;
        }
        if((v & 4) != 0) {
            c00 = v00.c;
        }
        if((v & 8) != 0) {
            r00 = v00.d;
        }
        return v00.copy(f, z, c00, r00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof V0)) {
            return false;
        }
        if(Float.compare(this.a, ((V0)object0).a) != 0) {
            return false;
        }
        if(this.b != ((V0)object0).b) {
            return false;
        }
        return A.areEqual(this.c, ((V0)object0).c) ? A.areEqual(this.d, ((V0)object0).d) : false;
    }

    public final c0 getCrossAxisAlignment() {
        return this.c;
    }

    public final boolean getFill() {
        return this.b;
    }

    public final r0 getFlowLayoutData() {
        return this.d;
    }

    public final float getWeight() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = j0.f(Float.hashCode(this.a) * 0x1F, 0x1F, this.b);
        int v1 = 0;
        int v2 = this.c == null ? 0 : this.c.hashCode();
        r0 r00 = this.d;
        if(r00 != null) {
            v1 = r00.hashCode();
        }
        return (v + v2) * 0x1F + v1;
    }

    public final void setCrossAxisAlignment(c0 c00) {
        this.c = c00;
    }

    public final void setFill(boolean z) {
        this.b = z;
    }

    public final void setFlowLayoutData(r0 r00) {
        this.d = r00;
    }

    public final void setWeight(float f) {
        this.a = f;
    }

    @Override
    public String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.b + ", crossAxisAlignment=" + this.c + ", flowLayoutData=" + this.d + ')';
    }
}

