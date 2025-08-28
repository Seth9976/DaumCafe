package androidx.compose.foundation;

import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.P;
import g0.j;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class r {
    public static final int $stable;
    public final float a;
    public final P b;

    public r(float f, P p0, s s0) {
        super();
        this.a = f;
        this.b = p0;
    }

    public final r copy-D5KLDUw(float f, P p0) {
        return new r(f, p0, null);
    }

    public static r copy-D5KLDUw$default(r r0, float f, P p0, int v, Object object0) {
        if((v & 1) != 0) {
            f = r0.a;
        }
        if((v & 2) != 0) {
            p0 = r0.b;
        }
        return r0.copy-D5KLDUw(f, p0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof r)) {
            return false;
        }
        return j.equals-impl0(this.a, ((r)object0).a) ? A.areEqual(this.b, ((r)object0).b) : false;
    }

    public final P getBrush() {
        return this.b;
    }

    public final float getWidth-D9Ej5fM() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + j.hashCode-impl(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("BorderStroke(width=");
        j0.w(this.a, ", brush=", stringBuilder0);
        stringBuilder0.append(this.b);
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

